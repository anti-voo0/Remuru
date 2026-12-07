.class public final Landroidx/compose/ui/text/platform/h;
.super Ljava/lang/Object;
.source "AndroidParagraphIntrinsics.android.kt"

# interfaces
.implements Landroidx/compose/ui/text/r0;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAndroidParagraphIntrinsics.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidParagraphIntrinsics.android.kt\nandroidx/compose/ui/text/platform/AndroidParagraphIntrinsics\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,205:1\n118#2:206\n35#2,5:207\n119#2:212\n*S KotlinDebug\n*F\n+ 1 AndroidParagraphIntrinsics.android.kt\nandroidx/compose/ui/text/platform/AndroidParagraphIntrinsics\n*L\n111#1:206\n111#1:207,5\n111#1:212\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0018\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\r\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0010\u0007\n\u0002\u0008\u0006\u0008\u0001\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0014\u0010\t\u001a\u0010\u0012\u000c\u0012\n\u0012\u0006\u0008\u0001\u0012\u00020\u00080\u00070\u0006\u0012\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\n0\u00070\u0006\u0012\u0006\u0010\r\u001a\u00020\u000c\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u00a2\u0006\u0004\u0008\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0012\u0010\u0013\u001a\u0004\u0008\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0016\u0010\u0017\u001a\u0004\u0008\u0018\u0010\u0019R%\u0010\t\u001a\u0010\u0012\u000c\u0012\n\u0012\u0006\u0008\u0001\u0012\u00020\u00080\u00070\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001a\u0010\u001b\u001a\u0004\u0008\u001c\u0010\u001dR#\u0010\u000b\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\n0\u00070\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001e\u0010\u001b\u001a\u0004\u0008\u001f\u0010\u001dR\u0017\u0010\r\u001a\u00020\u000c8\u0006\u00a2\u0006\u000c\n\u0004\u0008 \u0010!\u001a\u0004\u0008\"\u0010#R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001c\u0010$\u001a\u0004\u0008%\u0010&R\u001a\u0010,\u001a\u00020\'8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008(\u0010)\u001a\u0004\u0008*\u0010+R\u001a\u00100\u001a\u00020-8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008%\u0010.\u001a\u0004\u0008(\u0010/R\u001a\u00105\u001a\u0002018\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\"\u00102\u001a\u0004\u00083\u00104R\u0018\u00108\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00083\u00107R\u0014\u0010;\u001a\u0002098\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001f\u0010:R\u001a\u0010@\u001a\u00020<8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0018\u0010=\u001a\u0004\u0008>\u0010?R\u0014\u0010C\u001a\u00020A8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008 \u0010BR\u0014\u0010D\u001a\u00020A8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0016\u0010BR\u0014\u0010F\u001a\u0002098VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0012\u0010E\u00a8\u0006G"
    }
    d2 = {
        "Landroidx/compose/ui/text/platform/h;",
        "Landroidx/compose/ui/text/r0;",
        "",
        "text",
        "Landroidx/compose/ui/text/v4;",
        "style",
        "",
        "Landroidx/compose/ui/text/f$e;",
        "Landroidx/compose/ui/text/f$a;",
        "annotations",
        "Landroidx/compose/ui/text/w0;",
        "placeholders",
        "Landroidx/compose/ui/text/font/y$b;",
        "fontFamilyResolver",
        "Landroidx/compose/ui/unit/e;",
        "density",
        "<init>",
        "(Ljava/lang/String;Landroidx/compose/ui/text/v4;Ljava/util/List;Ljava/util/List;Landroidx/compose/ui/text/font/y$b;Landroidx/compose/ui/unit/e;)V",
        "a",
        "Ljava/lang/String;",
        "m",
        "()Ljava/lang/String;",
        "b",
        "Landroidx/compose/ui/text/v4;",
        "l",
        "()Landroidx/compose/ui/text/v4;",
        "c",
        "Ljava/util/List;",
        "f",
        "()Ljava/util/List;",
        "d",
        "k",
        "e",
        "Landroidx/compose/ui/text/font/y$b;",
        "i",
        "()Landroidx/compose/ui/text/font/y$b;",
        "Landroidx/compose/ui/unit/e;",
        "h",
        "()Landroidx/compose/ui/unit/e;",
        "Landroidx/compose/ui/text/platform/o;",
        "g",
        "Landroidx/compose/ui/text/platform/o;",
        "o",
        "()Landroidx/compose/ui/text/platform/o;",
        "textPaint",
        "",
        "Ljava/lang/CharSequence;",
        "()Ljava/lang/CharSequence;",
        "charSequence",
        "Landroidx/compose/ui/text/android/l0;",
        "Landroidx/compose/ui/text/android/l0;",
        "j",
        "()Landroidx/compose/ui/text/android/l0;",
        "layoutIntrinsics",
        "Landroidx/compose/ui/text/platform/d0;",
        "Landroidx/compose/ui/text/platform/d0;",
        "resolvedTypefaces",
        "",
        "Z",
        "emojiCompatProcessed",
        "",
        "I",
        "n",
        "()I",
        "textDirectionHeuristic",
        "",
        "()F",
        "maxIntrinsicWidth",
        "minIntrinsicWidth",
        "()Z",
        "hasStaleResolvedFonts",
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
        "SMAP\nAndroidParagraphIntrinsics.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidParagraphIntrinsics.android.kt\nandroidx/compose/ui/text/platform/AndroidParagraphIntrinsics\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,205:1\n118#2:206\n35#2,5:207\n119#2:212\n*S KotlinDebug\n*F\n+ 1 AndroidParagraphIntrinsics.android.kt\nandroidx/compose/ui/text/platform/AndroidParagraphIntrinsics\n*L\n111#1:206\n111#1:207,5\n111#1:212\n*E\n"
    }
.end annotation


# static fields
.field public static final m:I = 0x8


# instance fields
.field private final a:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/compose/ui/text/v4;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/compose/ui/text/f$e<",
            "+",
            "Landroidx/compose/ui/text/f$a;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/compose/ui/text/f$e<",
            "Landroidx/compose/ui/text/w0;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final e:Landroidx/compose/ui/text/font/y$b;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final f:Landroidx/compose/ui/unit/e;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final g:Landroidx/compose/ui/text/platform/o;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final h:Ljava/lang/CharSequence;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final i:Landroidx/compose/ui/text/android/l0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private j:Landroidx/compose/ui/text/platform/d0;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final k:Z

.field private final l:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Landroidx/compose/ui/text/v4;Ljava/util/List;Ljava/util/List;Landroidx/compose/ui/text/font/y$b;Landroidx/compose/ui/unit/e;)V
    .locals 9
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/text/v4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/ui/text/font/y$b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/ui/unit/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Landroidx/compose/ui/text/v4;",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/text/f$e<",
            "+",
            "Landroidx/compose/ui/text/f$a;",
            ">;>;",
            "Ljava/util/List<",
            "Landroidx/compose/ui/text/f$e<",
            "Landroidx/compose/ui/text/w0;",
            ">;>;",
            "Landroidx/compose/ui/text/font/y$b;",
            "Landroidx/compose/ui/unit/e;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/ui/text/platform/h;->a:Ljava/lang/String;

    .line 6
    iput-object p2, p0, Landroidx/compose/ui/text/platform/h;->b:Landroidx/compose/ui/text/v4;

    .line 8
    iput-object p3, p0, Landroidx/compose/ui/text/platform/h;->c:Ljava/util/List;

    .line 10
    iput-object p4, p0, Landroidx/compose/ui/text/platform/h;->d:Ljava/util/List;

    .line 12
    iput-object p5, p0, Landroidx/compose/ui/text/platform/h;->e:Landroidx/compose/ui/text/font/y$b;

    .line 14
    iput-object p6, p0, Landroidx/compose/ui/text/platform/h;->f:Landroidx/compose/ui/unit/e;

    .line 16
    new-instance p1, Landroidx/compose/ui/text/platform/o;

    .line 18
    invoke-interface {p6}, Landroidx/compose/ui/unit/e;->a()F

    .line 21
    move-result p4

    .line 22
    const/4 p5, 0x1

    .line 23
    invoke-direct {p1, p5, p4}, Landroidx/compose/ui/text/platform/o;-><init>(IF)V

    .line 26
    iput-object p1, p0, Landroidx/compose/ui/text/platform/h;->g:Landroidx/compose/ui/text/platform/o;

    .line 28
    invoke-static {p2}, Landroidx/compose/ui/text/platform/i;->b(Landroidx/compose/ui/text/v4;)Z

    .line 31
    move-result p4

    .line 32
    const/4 v0, 0x0

    .line 33
    if-nez p4, :cond_0

    .line 35
    move p4, v0

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    sget-object p4, Landroidx/compose/ui/text/platform/x;->a:Landroidx/compose/ui/text/platform/x;

    .line 39
    invoke-virtual {p4}, Landroidx/compose/ui/text/platform/x;->a()Landroidx/compose/runtime/d9;

    .line 42
    move-result-object p4

    .line 43
    invoke-interface {p4}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 46
    move-result-object p4

    .line 47
    check-cast p4, Ljava/lang/Boolean;

    .line 49
    invoke-virtual {p4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 52
    move-result p4

    .line 53
    :goto_0
    iput-boolean p4, p0, Landroidx/compose/ui/text/platform/h;->k:Z

    .line 55
    invoke-virtual {p2}, Landroidx/compose/ui/text/v4;->V()I

    .line 58
    move-result p4

    .line 59
    invoke-virtual {p2}, Landroidx/compose/ui/text/v4;->K()La1/e;

    .line 62
    move-result-object v1

    .line 63
    invoke-static {p4, v1}, Landroidx/compose/ui/text/platform/i;->d(ILa1/e;)I

    .line 66
    move-result p4

    .line 67
    iput p4, p0, Landroidx/compose/ui/text/platform/h;->l:I

    .line 69
    new-instance v7, Landroidx/compose/ui/text/platform/g;

    .line 71
    invoke-direct {v7, p0}, Landroidx/compose/ui/text/platform/g;-><init>(Landroidx/compose/ui/text/platform/h;)V

    .line 74
    invoke-virtual {p2}, Landroidx/compose/ui/text/v4;->Y()Landroidx/compose/ui/text/style/y;

    .line 77
    move-result-object p4

    .line 78
    invoke-static {p1, p4}, Lb1/e;->f(Landroidx/compose/ui/text/platform/o;Landroidx/compose/ui/text/style/y;)V

    .line 81
    invoke-virtual {p2}, Landroidx/compose/ui/text/v4;->o0()Landroidx/compose/ui/text/z3;

    .line 84
    move-result-object p2

    .line 85
    move-object p4, p3

    .line 86
    check-cast p4, Ljava/util/Collection;

    .line 88
    invoke-interface {p4}, Ljava/util/Collection;->size()I

    .line 91
    move-result p4

    .line 92
    move v1, v0

    .line 93
    :goto_1
    if-ge v1, p4, :cond_2

    .line 95
    invoke-interface {p3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 98
    move-result-object v2

    .line 99
    move-object v3, v2

    .line 100
    check-cast v3, Landroidx/compose/ui/text/f$e;

    .line 102
    invoke-virtual {v3}, Landroidx/compose/ui/text/f$e;->h()Ljava/lang/Object;

    .line 105
    move-result-object v3

    .line 106
    instance-of v3, v3, Landroidx/compose/ui/text/z3;

    .line 108
    if-eqz v3, :cond_1

    .line 110
    goto :goto_2

    .line 111
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 113
    goto :goto_1

    .line 114
    :cond_2
    const/4 v2, 0x0

    .line 115
    :goto_2
    if-eqz v2, :cond_3

    .line 117
    move p3, p5

    .line 118
    goto :goto_3

    .line 119
    :cond_3
    move p3, v0

    .line 120
    :goto_3
    invoke-static {p1, p2, v7, p6, p3}, Lb1/e;->a(Landroidx/compose/ui/text/platform/o;Landroidx/compose/ui/text/z3;Lkotlin/jvm/functions/Function4;Landroidx/compose/ui/unit/e;Z)Landroidx/compose/ui/text/z3;

    .line 123
    move-result-object p1

    .line 124
    if-eqz p1, :cond_6

    .line 126
    iget-object p2, p0, Landroidx/compose/ui/text/platform/h;->c:Ljava/util/List;

    .line 128
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 131
    move-result p2

    .line 132
    add-int/2addr p2, p5

    .line 133
    new-instance p3, Ljava/util/ArrayList;

    .line 135
    invoke-direct {p3, p2}, Ljava/util/ArrayList;-><init>(I)V

    .line 138
    move p4, v0

    .line 139
    :goto_4
    if-ge p4, p2, :cond_5

    .line 141
    if-nez p4, :cond_4

    .line 143
    new-instance p5, Landroidx/compose/ui/text/f$e;

    .line 145
    iget-object p6, p0, Landroidx/compose/ui/text/platform/h;->a:Ljava/lang/String;

    .line 147
    invoke-virtual {p6}, Ljava/lang/String;->length()I

    .line 150
    move-result p6

    .line 151
    invoke-direct {p5, p1, v0, p6}, Landroidx/compose/ui/text/f$e;-><init>(Ljava/lang/Object;II)V

    .line 154
    goto :goto_5

    .line 155
    :cond_4
    iget-object p5, p0, Landroidx/compose/ui/text/platform/h;->c:Ljava/util/List;

    .line 157
    add-int/lit8 p6, p4, -0x1

    .line 159
    invoke-interface {p5, p6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 162
    move-result-object p5

    .line 163
    check-cast p5, Landroidx/compose/ui/text/f$e;

    .line 165
    :goto_5
    invoke-virtual {p3, p5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 168
    add-int/lit8 p4, p4, 0x1

    .line 170
    goto :goto_4

    .line 171
    :cond_5
    :goto_6
    move-object v4, p3

    .line 172
    goto :goto_7

    .line 173
    :cond_6
    iget-object p3, p0, Landroidx/compose/ui/text/platform/h;->c:Ljava/util/List;

    .line 175
    goto :goto_6

    .line 176
    :goto_7
    iget-object v1, p0, Landroidx/compose/ui/text/platform/h;->a:Ljava/lang/String;

    .line 178
    iget-object p1, p0, Landroidx/compose/ui/text/platform/h;->g:Landroidx/compose/ui/text/platform/o;

    .line 180
    invoke-virtual {p1}, Landroid/graphics/Paint;->getTextSize()F

    .line 183
    move-result v2

    .line 184
    iget-object v3, p0, Landroidx/compose/ui/text/platform/h;->b:Landroidx/compose/ui/text/v4;

    .line 186
    iget-object v5, p0, Landroidx/compose/ui/text/platform/h;->d:Ljava/util/List;

    .line 188
    iget-object v6, p0, Landroidx/compose/ui/text/platform/h;->f:Landroidx/compose/ui/unit/e;

    .line 190
    iget-boolean v8, p0, Landroidx/compose/ui/text/platform/h;->k:Z

    .line 192
    invoke-static/range {v1 .. v8}, Landroidx/compose/ui/text/platform/f;->a(Ljava/lang/String;FLandroidx/compose/ui/text/v4;Ljava/util/List;Ljava/util/List;Landroidx/compose/ui/unit/e;Lkotlin/jvm/functions/Function4;Z)Ljava/lang/CharSequence;

    .line 195
    move-result-object p1

    .line 196
    iput-object p1, p0, Landroidx/compose/ui/text/platform/h;->h:Ljava/lang/CharSequence;

    .line 198
    new-instance p2, Landroidx/compose/ui/text/android/l0;

    .line 200
    iget-object p3, p0, Landroidx/compose/ui/text/platform/h;->g:Landroidx/compose/ui/text/platform/o;

    .line 202
    iget p4, p0, Landroidx/compose/ui/text/platform/h;->l:I

    .line 204
    invoke-direct {p2, p1, p3, p4}, Landroidx/compose/ui/text/android/l0;-><init>(Ljava/lang/CharSequence;Landroid/text/TextPaint;I)V

    .line 207
    iput-object p2, p0, Landroidx/compose/ui/text/platform/h;->i:Landroidx/compose/ui/text/android/l0;

    .line 209
    return-void
.end method

.method public static synthetic c(Landroidx/compose/ui/text/platform/h;Landroidx/compose/ui/text/font/y;Landroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;)Landroid/graphics/Typeface;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/ui/text/platform/h;->d(Landroidx/compose/ui/text/platform/h;Landroidx/compose/ui/text/font/y;Landroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;)Landroid/graphics/Typeface;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final d(Landroidx/compose/ui/text/platform/h;Landroidx/compose/ui/text/font/y;Landroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;)Landroid/graphics/Typeface;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/platform/h;->e:Landroidx/compose/ui/text/font/y$b;

    .line 3
    invoke-virtual {p3}, Landroidx/compose/ui/text/font/q0;->j()I

    .line 6
    move-result p3

    .line 7
    invoke-virtual {p4}, Landroidx/compose/ui/text/font/r0;->n()I

    .line 10
    move-result p4

    .line 11
    invoke-interface {v0, p1, p2, p3, p4}, Landroidx/compose/ui/text/font/y$b;->b(Landroidx/compose/ui/text/font/y;Landroidx/compose/ui/text/font/v0;II)Landroidx/compose/runtime/d9;

    .line 14
    move-result-object p1

    .line 15
    instance-of p2, p1, Landroidx/compose/ui/text/font/v1$b;

    .line 17
    if-nez p2, :cond_0

    .line 19
    new-instance p2, Landroidx/compose/ui/text/platform/d0;

    .line 21
    iget-object p3, p0, Landroidx/compose/ui/text/platform/h;->j:Landroidx/compose/ui/text/platform/d0;

    .line 23
    invoke-direct {p2, p1, p3}, Landroidx/compose/ui/text/platform/d0;-><init>(Landroidx/compose/runtime/d9;Landroidx/compose/ui/text/platform/d0;)V

    .line 26
    iput-object p2, p0, Landroidx/compose/ui/text/platform/h;->j:Landroidx/compose/ui/text/platform/d0;

    .line 28
    invoke-virtual {p2}, Landroidx/compose/ui/text/platform/d0;->b()Landroid/graphics/Typeface;

    .line 31
    move-result-object p0

    .line 32
    return-object p0

    .line 33
    :cond_0
    check-cast p1, Landroidx/compose/ui/text/font/v1$b;

    .line 35
    invoke-virtual {p1}, Landroidx/compose/ui/text/font/v1$b;->getValue()Ljava/lang/Object;

    .line 38
    move-result-object p0

    .line 39
    const-string p1, "null cannot be cast to non-null type android.graphics.Typeface"

    .line 41
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 44
    check-cast p0, Landroid/graphics/Typeface;

    .line 46
    return-object p0
.end method


# virtual methods
.method public a()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/platform/h;->j:Landroidx/compose/ui/text/platform/d0;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    invoke-virtual {v0}, Landroidx/compose/ui/text/platform/d0;->c()Z

    .line 9
    move-result v0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move v0, v1

    .line 12
    :goto_0
    if-nez v0, :cond_2

    .line 14
    iget-boolean v0, p0, Landroidx/compose/ui/text/platform/h;->k:Z

    .line 16
    if-nez v0, :cond_1

    .line 18
    iget-object v0, p0, Landroidx/compose/ui/text/platform/h;->b:Landroidx/compose/ui/text/v4;

    .line 20
    invoke-static {v0}, Landroidx/compose/ui/text/platform/i;->b(Landroidx/compose/ui/text/v4;)Z

    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_1

    .line 26
    sget-object v0, Landroidx/compose/ui/text/platform/x;->a:Landroidx/compose/ui/text/platform/x;

    .line 28
    invoke-virtual {v0}, Landroidx/compose/ui/text/platform/x;->a()Landroidx/compose/runtime/d9;

    .line 31
    move-result-object v0

    .line 32
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Ljava/lang/Boolean;

    .line 38
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 41
    move-result v0

    .line 42
    if-eqz v0, :cond_1

    .line 44
    goto :goto_1

    .line 45
    :cond_1
    return v1

    .line 46
    :cond_2
    :goto_1
    const/4 v0, 0x1

    .line 47
    return v0
.end method

.method public b()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/platform/h;->i:Landroidx/compose/ui/text/android/l0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/text/android/l0;->h()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public e()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/platform/h;->i:Landroidx/compose/ui/text/android/l0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/text/android/l0;->g()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final f()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/compose/ui/text/f$e<",
            "+",
            "Landroidx/compose/ui/text/f$a;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/platform/h;->c:Ljava/util/List;

    .line 3
    return-object v0
.end method

.method public final g()Ljava/lang/CharSequence;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/platform/h;->h:Ljava/lang/CharSequence;

    .line 3
    return-object v0
.end method

.method public final h()Landroidx/compose/ui/unit/e;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/platform/h;->f:Landroidx/compose/ui/unit/e;

    .line 3
    return-object v0
.end method

.method public final i()Landroidx/compose/ui/text/font/y$b;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/platform/h;->e:Landroidx/compose/ui/text/font/y$b;

    .line 3
    return-object v0
.end method

.method public final j()Landroidx/compose/ui/text/android/l0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/platform/h;->i:Landroidx/compose/ui/text/android/l0;

    .line 3
    return-object v0
.end method

.method public final k()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/compose/ui/text/f$e<",
            "Landroidx/compose/ui/text/w0;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/platform/h;->d:Ljava/util/List;

    .line 3
    return-object v0
.end method

.method public final l()Landroidx/compose/ui/text/v4;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/platform/h;->b:Landroidx/compose/ui/text/v4;

    .line 3
    return-object v0
.end method

.method public final m()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/platform/h;->a:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final n()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/text/platform/h;->l:I

    .line 3
    return v0
.end method

.method public final o()Landroidx/compose/ui/text/platform/o;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/platform/h;->g:Landroidx/compose/ui/text/platform/o;

    .line 3
    return-object v0
.end method
