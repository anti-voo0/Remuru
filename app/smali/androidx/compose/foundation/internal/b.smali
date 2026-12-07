.class public final Landroidx/compose/foundation/internal/b;
.super Ljava/lang/Object;
.source "ClipboardUtils.android.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nClipboardUtils.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClipboardUtils.android.kt\nandroidx/compose/foundation/internal/ClipboardUtils_androidKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,571:1\n35#2,5:572\n*S KotlinDebug\n*F\n+ 1 ClipboardUtils.android.kt\nandroidx/compose/foundation/internal/ClipboardUtils_androidKt\n*L\n109#1:572,5\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\r\n\u0002\u0008\u0006\n\u0002\u0010\u0005\n\u0002\u0008$\n\u0002\u0010\u0008\n\u0002\u0008\u001a\u001a\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0080@\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u001a\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0004*\u00020\u0000H\u0080@\u00a2\u0006\u0004\u0008\u0005\u0010\u0003\u001a\u0017\u0010\u0006\u001a\u0004\u0018\u00010\u0000*\u0004\u0018\u00010\u0004H\u0000\u00a2\u0006\u0004\u0008\u0006\u0010\u0007\u001a\u0015\u0010\t\u001a\u00020\u0008*\u0004\u0018\u00010\u0000H\u0000\u00a2\u0006\u0004\u0008\t\u0010\n\u001a\u0013\u0010\u000c\u001a\u00020\u0008*\u00020\u000bH\u0000\u00a2\u0006\u0004\u0008\u000c\u0010\r\u001a\u0013\u0010\u000e\u001a\u00020\u0008*\u00020\u000bH\u0000\u00a2\u0006\u0004\u0008\u000e\u0010\r\u001a\u0013\u0010\u0010\u001a\u00020\u000f*\u00020\u0004H\u0000\u00a2\u0006\u0004\u0008\u0010\u0010\u0011\u001a\u0017\u0010\u0012\u001a\u0004\u0018\u00010\u0004*\u0004\u0018\u00010\u000fH\u0000\u00a2\u0006\u0004\u0008\u0012\u0010\u0013\"\u0014\u0010\u0015\u001a\u00020\u00018\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010\u0014\"\u0014\u0010\u0018\u001a\u00020\u00168\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010\u0017\"\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\t\u0010\u0017\"\u0014\u0010\u001a\u001a\u00020\u00168\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010\u0017\"\u0014\u0010\u001b\u001a\u00020\u00168\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010\u0017\"\u0014\u0010\u001c\u001a\u00020\u00168\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010\u0017\"\u0014\u0010\u001d\u001a\u00020\u00168\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0002\u0010\u0017\"\u0014\u0010\u001e\u001a\u00020\u00168\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0006\u0010\u0017\"\u0014\u0010 \u001a\u00020\u00168\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u001f\u0010\u0017\"\u0014\u0010\"\u001a\u00020\u00168\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008!\u0010\u0017\"\u0014\u0010$\u001a\u00020\u00168\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008#\u0010\u0017\"\u0014\u0010&\u001a\u00020\u00168\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008%\u0010\u0017\"\u0014\u0010(\u001a\u00020\u00168\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\'\u0010\u0017\"\u0014\u0010*\u001a\u00020\u00168\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008)\u0010\u0017\"\u0014\u0010,\u001a\u00020\u00168\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008+\u0010\u0017\"\u0014\u0010.\u001a\u00020\u00168\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008-\u0010\u0017\"\u0014\u00100\u001a\u00020\u00168\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008/\u0010\u0017\"\u0014\u00102\u001a\u00020\u00168\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u00081\u0010\u0017\"\u0014\u00104\u001a\u00020\u00168\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u00083\u0010\u0017\"\u0014\u00106\u001a\u00020\u00168\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u00085\u0010\u0017\"\u0014\u00108\u001a\u00020\u00168\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u00087\u0010\u0017\"\u0014\u0010:\u001a\u00020\u00168\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u00089\u0010\u0017\"\u0014\u0010>\u001a\u00020;8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008<\u0010=\"\u0014\u0010@\u001a\u00020;8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008?\u0010=\"\u0014\u0010B\u001a\u00020;8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008A\u0010=\"\u0014\u0010D\u001a\u00020;8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008C\u0010=\"\u0014\u0010F\u001a\u00020;8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008E\u0010=\"\u0014\u0010G\u001a\u00020;8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0017\u0010=\"\u0014\u0010I\u001a\u00020;8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008H\u0010=\"\u0014\u0010K\u001a\u00020;8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008J\u0010=\"\u0014\u0010M\u001a\u00020;8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008L\u0010=\"\u0014\u0010O\u001a\u00020;8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008N\u0010=\"\u0014\u0010Q\u001a\u00020;8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008P\u0010=\"\u0014\u0010S\u001a\u00020;8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008R\u0010=\"\u0014\u0010T\u001a\u00020;8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008=\u0010=\u00a8\u0006U"
    }
    d2 = {
        "Landroidx/compose/ui/platform/f1;",
        "",
        "g",
        "(Landroidx/compose/ui/platform/f1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Landroidx/compose/ui/text/f;",
        "f",
        "h",
        "(Landroidx/compose/ui/text/f;)Landroidx/compose/ui/platform/f1;",
        "",
        "c",
        "(Landroidx/compose/ui/platform/f1;)Z",
        "Landroidx/compose/ui/platform/h1;",
        "d",
        "(Landroidx/compose/ui/platform/h1;)Z",
        "e",
        "",
        "b",
        "(Landroidx/compose/ui/text/f;)Ljava/lang/CharSequence;",
        "a",
        "(Ljava/lang/CharSequence;)Landroidx/compose/ui/text/f;",
        "Ljava/lang/String;",
        "PLAIN_TEXT_LABEL",
        "",
        "B",
        "UNIT_TYPE_UNSPECIFIED",
        "UNIT_TYPE_SP",
        "UNIT_TYPE_EM",
        "FONT_STYLE_NORMAL",
        "FONT_STYLE_ITALIC",
        "FONT_SYNTHESIS_NONE",
        "FONT_SYNTHESIS_ALL",
        "i",
        "FONT_SYNTHESIS_WEIGHT",
        "j",
        "FONT_SYNTHESIS_STYLE",
        "k",
        "COLOR_ID",
        "l",
        "FONT_SIZE_ID",
        "m",
        "FONT_WEIGHT_ID",
        "n",
        "FONT_STYLE_ID",
        "o",
        "FONT_SYNTHESIS_ID",
        "p",
        "FONT_FEATURE_SETTINGS_ID",
        "q",
        "LETTER_SPACING_ID",
        "r",
        "BASELINE_SHIFT_ID",
        "s",
        "TEXT_GEOMETRIC_TRANSFORM_ID",
        "t",
        "BACKGROUND_ID",
        "u",
        "TEXT_DECORATION_ID",
        "v",
        "SHADOW_ID",
        "",
        "w",
        "I",
        "BYTE_SIZE",
        "x",
        "INT_SIZE",
        "y",
        "FLOAT_SIZE",
        "z",
        "LONG_SIZE",
        "A",
        "COLOR_SIZE",
        "TEXT_UNIT_SIZE",
        "C",
        "FONT_WEIGHT_SIZE",
        "D",
        "FONT_STYLE_SIZE",
        "E",
        "FONT_SYNTHESIS_SIZE",
        "F",
        "BASELINE_SHIFT_SIZE",
        "G",
        "TEXT_GEOMETRIC_TRANSFORM_SIZE",
        "H",
        "TEXT_DECORATION_SIZE",
        "SHADOW_SIZE",
        "foundation"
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
        "SMAP\nClipboardUtils.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClipboardUtils.android.kt\nandroidx/compose/foundation/internal/ClipboardUtils_androidKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,571:1\n35#2,5:572\n*S KotlinDebug\n*F\n+ 1 ClipboardUtils.android.kt\nandroidx/compose/foundation/internal/ClipboardUtils_androidKt\n*L\n109#1:572,5\n*E\n"
    }
.end annotation


# static fields
.field private static final A:I = 0x8

.field private static final B:I = 0x5

.field private static final C:I = 0x4

.field private static final D:I = 0x1

.field private static final E:I = 0x1

.field private static final F:I = 0x4

.field private static final G:I = 0x8

.field private static final H:I = 0x4

.field private static final I:I = 0x14

.field private static final a:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final b:B = 0x0t

.field private static final c:B = 0x1t

.field private static final d:B = 0x2t

.field private static final e:B = 0x0t

.field private static final f:B = 0x1t

.field private static final g:B = 0x0t

.field private static final h:B = 0x1t

.field private static final i:B = 0x2t

.field private static final j:B = 0x3t

.field private static final k:B = 0x1t

.field private static final l:B = 0x2t

.field private static final m:B = 0x3t

.field private static final n:B = 0x4t

.field private static final o:B = 0x5t

.field private static final p:B = 0x6t

.field private static final q:B = 0x7t

.field private static final r:B = 0x8t

.field private static final s:B = 0x9t

.field private static final t:B = 0xat

.field private static final u:B = 0xbt

.field private static final v:B = 0xct

.field private static final w:I = 0x1

.field private static final x:I = 0x4

.field private static final y:I = 0x4

.field private static final z:I = 0x8


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "plain text"

    sput-object v0, Landroidx/compose/foundation/internal/b;->a:Ljava/lang/String;

    return-void
.end method

.method public static final a(Ljava/lang/CharSequence;)Landroidx/compose/ui/text/f;
    .locals 10
    .param p0    # Ljava/lang/CharSequence;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_0

    .line 4
    return-object v0

    .line 5
    :cond_0
    instance-of v1, p0, Landroid/text/Spanned;

    .line 7
    if-nez v1, :cond_1

    .line 9
    new-instance v1, Landroidx/compose/ui/text/f;

    .line 11
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 14
    move-result-object p0

    .line 15
    const/4 v2, 0x2

    .line 16
    invoke-direct {v1, p0, v0, v2, v0}, Landroidx/compose/ui/text/f;-><init>(Ljava/lang/String;Ljava/util/List;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 19
    return-object v1

    .line 20
    :cond_1
    move-object v0, p0

    .line 21
    check-cast v0, Landroid/text/Spanned;

    .line 23
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 26
    move-result v1

    .line 27
    const-class v2, Landroid/text/Annotation;

    .line 29
    const/4 v3, 0x0

    .line 30
    invoke-interface {v0, v3, v1, v2}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    .line 33
    move-result-object v1

    .line 34
    check-cast v1, [Landroid/text/Annotation;

    .line 36
    new-instance v6, Ljava/util/ArrayList;

    .line 38
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 41
    invoke-static {v1}, Lkotlin/collections/ArraysKt;->Oe([Ljava/lang/Object;)I

    .line 44
    move-result v2

    .line 45
    if-ltz v2, :cond_3

    .line 47
    :goto_0
    aget-object v4, v1, v3

    .line 49
    invoke-virtual {v4}, Landroid/text/Annotation;->getKey()Ljava/lang/String;

    .line 52
    move-result-object v5

    .line 53
    const-string v7, "androidx.compose.text.SpanStyle"

    .line 55
    invoke-static {v5, v7}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 58
    move-result v5

    .line 59
    if-nez v5, :cond_2

    .line 61
    goto :goto_1

    .line 62
    :cond_2
    invoke-interface {v0, v4}, Landroid/text/Spanned;->getSpanStart(Ljava/lang/Object;)I

    .line 65
    move-result v5

    .line 66
    invoke-interface {v0, v4}, Landroid/text/Spanned;->getSpanEnd(Ljava/lang/Object;)I

    .line 69
    move-result v7

    .line 70
    new-instance v8, Landroidx/compose/foundation/internal/c;

    .line 72
    invoke-virtual {v4}, Landroid/text/Annotation;->getValue()Ljava/lang/String;

    .line 75
    move-result-object v4

    .line 76
    invoke-direct {v8, v4}, Landroidx/compose/foundation/internal/c;-><init>(Ljava/lang/String;)V

    .line 79
    invoke-virtual {v8}, Landroidx/compose/foundation/internal/c;->k()Landroidx/compose/ui/text/z3;

    .line 82
    move-result-object v4

    .line 83
    new-instance v8, Landroidx/compose/ui/text/f$e;

    .line 85
    invoke-direct {v8, v4, v5, v7}, Landroidx/compose/ui/text/f$e;-><init>(Ljava/lang/Object;II)V

    .line 88
    invoke-interface {v6, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 91
    :goto_1
    if-eq v3, v2, :cond_3

    .line 93
    add-int/lit8 v3, v3, 0x1

    .line 95
    goto :goto_0

    .line 96
    :cond_3
    new-instance v4, Landroidx/compose/ui/text/f;

    .line 98
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 101
    move-result-object v5

    .line 102
    const/4 v8, 0x4

    .line 103
    const/4 v9, 0x0

    .line 104
    const/4 v7, 0x0

    .line 105
    invoke-direct/range {v4 .. v9}, Landroidx/compose/ui/text/f;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/util/List;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 108
    return-object v4
.end method

.method public static final b(Landroidx/compose/ui/text/f;)Ljava/lang/CharSequence;
    .locals 9
    .param p0    # Landroidx/compose/ui/text/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/text/f;->i()Ljava/util/List;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    invoke-virtual {p0}, Landroidx/compose/ui/text/f;->m()Ljava/lang/String;

    .line 14
    move-result-object p0

    .line 15
    return-object p0

    .line 16
    :cond_0
    new-instance v0, Landroid/text/SpannableString;

    .line 18
    invoke-virtual {p0}, Landroidx/compose/ui/text/f;->m()Ljava/lang/String;

    .line 21
    move-result-object v1

    .line 22
    invoke-direct {v0, v1}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    .line 25
    new-instance v1, Landroidx/compose/foundation/internal/e;

    .line 27
    invoke-direct {v1}, Landroidx/compose/foundation/internal/e;-><init>()V

    .line 30
    invoke-virtual {p0}, Landroidx/compose/ui/text/f;->i()Ljava/util/List;

    .line 33
    move-result-object p0

    .line 34
    move-object v2, p0

    .line 35
    check-cast v2, Ljava/util/Collection;

    .line 37
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 40
    move-result v2

    .line 41
    const/4 v3, 0x0

    .line 42
    :goto_0
    if-ge v3, v2, :cond_1

    .line 44
    invoke-interface {p0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 47
    move-result-object v4

    .line 48
    check-cast v4, Landroidx/compose/ui/text/f$e;

    .line 50
    invoke-virtual {v4}, Landroidx/compose/ui/text/f$e;->a()Ljava/lang/Object;

    .line 53
    move-result-object v5

    .line 54
    check-cast v5, Landroidx/compose/ui/text/z3;

    .line 56
    invoke-virtual {v4}, Landroidx/compose/ui/text/f$e;->b()I

    .line 59
    move-result v6

    .line 60
    invoke-virtual {v4}, Landroidx/compose/ui/text/f$e;->c()I

    .line 63
    move-result v4

    .line 64
    invoke-virtual {v1}, Landroidx/compose/foundation/internal/e;->q()V

    .line 67
    invoke-virtual {v1, v5}, Landroidx/compose/foundation/internal/e;->e(Landroidx/compose/ui/text/z3;)V

    .line 70
    new-instance v5, Landroid/text/Annotation;

    .line 72
    const-string v7, "androidx.compose.text.SpanStyle"

    .line 74
    invoke-virtual {v1}, Landroidx/compose/foundation/internal/e;->p()Ljava/lang/String;

    .line 77
    move-result-object v8

    .line 78
    invoke-direct {v5, v7, v8}, Landroid/text/Annotation;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 81
    const/16 v7, 0x21

    .line 83
    invoke-virtual {v0, v5, v6, v4, v7}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 86
    add-int/lit8 v3, v3, 0x1

    .line 88
    goto :goto_0

    .line 89
    :cond_1
    return-object v0
.end method

.method public static final c(Landroidx/compose/ui/platform/f1;)Z
    .locals 0
    .param p0    # Landroidx/compose/ui/platform/f1;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/internal/a;->a(Landroidx/compose/ui/platform/f1;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final d(Landroidx/compose/ui/platform/h1;)Z
    .locals 0
    .param p0    # Landroidx/compose/ui/platform/h1;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public static final e(Landroidx/compose/ui/platform/h1;)Z
    .locals 0
    .param p0    # Landroidx/compose/ui/platform/h1;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public static final f(Landroidx/compose/ui/platform/f1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .param p0    # Landroidx/compose/ui/platform/f1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/platform/f1;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/ui/text/f;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/internal/a;->c(Landroidx/compose/ui/platform/f1;)Landroidx/compose/ui/text/f;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final g(Landroidx/compose/ui/platform/f1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .param p0    # Landroidx/compose/ui/platform/f1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/platform/f1;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/internal/a;->d(Landroidx/compose/ui/platform/f1;)Ljava/lang/String;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final h(Landroidx/compose/ui/text/f;)Landroidx/compose/ui/platform/f1;
    .locals 0
    .param p0    # Landroidx/compose/ui/text/f;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/internal/a;->e(Landroidx/compose/ui/text/f;)Landroidx/compose/ui/platform/f1;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
