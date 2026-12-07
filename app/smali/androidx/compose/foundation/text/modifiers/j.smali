.class public final Landroidx/compose/foundation/text/modifiers/j;
.super Ljava/lang/Object;
.source "ParagraphLayoutCache.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nParagraphLayoutCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParagraphLayoutCache.kt\nandroidx/compose/foundation/text/modifiers/ParagraphLayoutCache\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 6 Constraints.kt\nandroidx/compose/ui/unit/Constraints\n*L\n1#1,429:1\n30#2:430\n30#2:433\n30#2:439\n30#2:445\n80#3:431\n80#3:434\n85#3:436\n90#3:438\n80#3:440\n85#3:442\n90#3:444\n80#3:446\n1#4:432\n54#5:435\n59#5:437\n54#5:441\n59#5:443\n202#6:447\n*S KotlinDebug\n*F\n+ 1 ParagraphLayoutCache.kt\nandroidx/compose/foundation/text/modifiers/ParagraphLayoutCache\n*L\n99#1:430\n173#1:433\n190#1:439\n355#1:445\n99#1:431\n173#1:434\n178#1:436\n179#1:438\n190#1:440\n195#1:442\n195#1:444\n355#1:446\n178#1:435\n179#1:437\n195#1:441\n195#1:443\n373#1:447\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0013\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000f\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0010\t\n\u0002\u0008\u0004\u0008\u0001\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0008\u0008\u0002\u0010\t\u001a\u00020\u0008\u0012\u0008\u0008\u0002\u0010\u000b\u001a\u00020\n\u0012\u0008\u0008\u0002\u0010\r\u001a\u00020\u000c\u0012\u0008\u0008\u0002\u0010\u000e\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J)\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u001f\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0002\u00a2\u0006\u0004\u0008\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0013H\u0002\u00a2\u0006\u0004\u0008!\u0010\"J\u001d\u0010#\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018\u00a2\u0006\u0004\u0008#\u0010 J\u001d\u0010%\u001a\u00020\u000c2\u0006\u0010$\u001a\u00020\u000c2\u0006\u0010\u0019\u001a\u00020\u0018\u00a2\u0006\u0004\u0008%\u0010&JE\u0010\'\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000e\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\'\u0010(J\u001f\u0010*\u001a\u00020)2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0000\u00a2\u0006\u0004\u0008*\u0010+J\u0017\u0010-\u001a\u0004\u0018\u00010,2\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008-\u0010.J\u0015\u0010/\u001a\u00020\u000c2\u0006\u0010\u0019\u001a\u00020\u0018\u00a2\u0006\u0004\u0008/\u00100J\u0015\u00101\u001a\u00020\u000c2\u0006\u0010\u0019\u001a\u00020\u0018\u00a2\u0006\u0004\u00081\u00100J\u000f\u00102\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u00082\u00103R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00084\u00105R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00086\u00107R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00088\u00109R\u0016\u0010\t\u001a\u00020\u00088\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008:\u0010;R\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008<\u0010=R\u0016\u0010\r\u001a\u00020\u000c8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008>\u0010;R\u0016\u0010\u000e\u001a\u00020\u000c8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008?\u0010;R\u0016\u0010B\u001a\u00020@8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008%\u0010AR.\u0010I\u001a\u0004\u0018\u00010C2\u0008\u0010D\u001a\u0004\u0018\u00010C8\u0000@@X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008*\u0010E\u001a\u0004\u00084\u0010F\"\u0004\u0008G\u0010HR$\u0010N\u001a\u0004\u0018\u00010)8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008#\u0010J\u001a\u0004\u0008?\u0010K\"\u0004\u0008L\u0010MR\"\u0010R\u001a\u00020\n8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008!\u0010=\u001a\u0004\u00086\u0010O\"\u0004\u0008P\u0010QR\"\u0010V\u001a\u00020S8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u00081\u0010A\u001a\u0004\u0008<\u0010T\"\u0004\u0008U\u0010\u0015R\u0018\u0010Y\u001a\u0004\u0018\u00010W8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008/\u0010XR\u0018\u0010[\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001f\u0010ZR\u0018\u0010]\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\\R\u0016\u0010^\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008G\u0010AR\u0016\u0010_\u001a\u00020\u000c8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008P\u0010;R\u0016\u0010a\u001a\u00020\u000c8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008`\u0010;R(\u0010c\u001a\u00020b8\u0000@\u0000X\u0081\u000e\u00a2\u0006\u0018\n\u0004\u0008\u001d\u0010A\u0012\u0004\u0008:\u0010\"\u001a\u0004\u00088\u0010T\"\u0004\u0008`\u0010\u0015R\u0014\u0010e\u001a\u00020\u00138@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008>\u0010d\u00a8\u0006f"
    }
    d2 = {
        "Landroidx/compose/foundation/text/modifiers/j;",
        "",
        "",
        "text",
        "Landroidx/compose/ui/text/v4;",
        "style",
        "Landroidx/compose/ui/text/font/y$b;",
        "fontFamilyResolver",
        "Landroidx/compose/ui/text/style/z;",
        "overflow",
        "",
        "softWrap",
        "",
        "maxLines",
        "minLines",
        "<init>",
        "(Ljava/lang/String;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/font/y$b;IZIILkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "Landroidx/compose/foundation/text/modifiers/b;",
        "op",
        "",
        "o",
        "(J)V",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "Landroidx/compose/ui/unit/x;",
        "layoutDirection",
        "x",
        "(JLandroidx/compose/ui/unit/x;Landroidx/compose/ui/text/v4;)J",
        "Landroidx/compose/ui/text/r0;",
        "s",
        "(Landroidx/compose/ui/unit/x;)Landroidx/compose/ui/text/r0;",
        "n",
        "(JLandroidx/compose/ui/unit/x;)Z",
        "k",
        "()V",
        "j",
        "width",
        "h",
        "(ILandroidx/compose/ui/unit/x;)I",
        "w",
        "(Ljava/lang/String;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/font/y$b;IZII)V",
        "Landroidx/compose/ui/text/o0;",
        "i",
        "(JLandroidx/compose/ui/unit/x;)Landroidx/compose/ui/text/o0;",
        "Landroidx/compose/ui/text/m4;",
        "v",
        "(Landroidx/compose/ui/text/v4;)Landroidx/compose/ui/text/m4;",
        "m",
        "(Landroidx/compose/ui/unit/x;)I",
        "l",
        "toString",
        "()Ljava/lang/String;",
        "a",
        "Ljava/lang/String;",
        "b",
        "Landroidx/compose/ui/text/v4;",
        "c",
        "Landroidx/compose/ui/text/font/y$b;",
        "d",
        "I",
        "e",
        "Z",
        "f",
        "g",
        "Landroidx/compose/foundation/text/modifiers/a;",
        "J",
        "lastDensity",
        "Landroidx/compose/ui/unit/e;",
        "value",
        "Landroidx/compose/ui/unit/e;",
        "()Landroidx/compose/ui/unit/e;",
        "p",
        "(Landroidx/compose/ui/unit/e;)V",
        "density",
        "Landroidx/compose/ui/text/o0;",
        "()Landroidx/compose/ui/text/o0;",
        "u",
        "(Landroidx/compose/ui/text/o0;)V",
        "paragraph",
        "()Z",
        "q",
        "(Z)V",
        "didOverflow",
        "Landroidx/compose/ui/unit/v;",
        "()J",
        "t",
        "layoutSize",
        "Landroidx/compose/foundation/text/modifiers/d;",
        "Landroidx/compose/foundation/text/modifiers/d;",
        "mMinLinesConstrainer",
        "Landroidx/compose/ui/text/r0;",
        "paragraphIntrinsics",
        "Landroidx/compose/ui/unit/x;",
        "intrinsicsLayoutDirection",
        "prevConstraints",
        "cachedIntrinsicHeightInputWidth",
        "r",
        "cachedIntrinsicHeight",
        "",
        "historyFlag",
        "()Lkotlin/Unit;",
        "observeFontChanges",
        "foundation"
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
        "SMAP\nParagraphLayoutCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParagraphLayoutCache.kt\nandroidx/compose/foundation/text/modifiers/ParagraphLayoutCache\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 6 Constraints.kt\nandroidx/compose/ui/unit/Constraints\n*L\n1#1,429:1\n30#2:430\n30#2:433\n30#2:439\n30#2:445\n80#3:431\n80#3:434\n85#3:436\n90#3:438\n80#3:440\n85#3:442\n90#3:444\n80#3:446\n1#4:432\n54#5:435\n59#5:437\n54#5:441\n59#5:443\n202#6:447\n*S KotlinDebug\n*F\n+ 1 ParagraphLayoutCache.kt\nandroidx/compose/foundation/text/modifiers/ParagraphLayoutCache\n*L\n99#1:430\n173#1:433\n190#1:439\n355#1:445\n99#1:431\n173#1:434\n178#1:436\n179#1:438\n190#1:440\n195#1:442\n195#1:444\n355#1:446\n178#1:435\n179#1:437\n195#1:441\n195#1:443\n373#1:447\n*E\n"
    }
.end annotation


# static fields
.field public static final t:I = 0x8


# instance fields
.field private a:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private b:Landroidx/compose/ui/text/v4;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private c:Landroidx/compose/ui/text/font/y$b;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private d:I

.field private e:Z

.field private f:I

.field private g:I

.field private h:J

.field private i:Landroidx/compose/ui/unit/e;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private j:Landroidx/compose/ui/text/o0;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private k:Z

.field private l:J

.field private m:Landroidx/compose/foundation/text/modifiers/d;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private n:Landroidx/compose/ui/text/r0;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private o:Landroidx/compose/ui/unit/x;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private p:J

.field private q:I

.field private r:I

.field private s:J


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/font/y$b;IZII)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/compose/foundation/text/modifiers/j;->a:Ljava/lang/String;

    .line 4
    iput-object p2, p0, Landroidx/compose/foundation/text/modifiers/j;->b:Landroidx/compose/ui/text/v4;

    .line 5
    iput-object p3, p0, Landroidx/compose/foundation/text/modifiers/j;->c:Landroidx/compose/ui/text/font/y$b;

    .line 6
    iput p4, p0, Landroidx/compose/foundation/text/modifiers/j;->d:I

    .line 7
    iput-boolean p5, p0, Landroidx/compose/foundation/text/modifiers/j;->e:Z

    .line 8
    iput p6, p0, Landroidx/compose/foundation/text/modifiers/j;->f:I

    .line 9
    iput p7, p0, Landroidx/compose/foundation/text/modifiers/j;->g:I

    .line 10
    sget-object p1, Landroidx/compose/foundation/text/modifiers/a;->b:Landroidx/compose/foundation/text/modifiers/a$a;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    invoke-static {}, Landroidx/compose/foundation/text/modifiers/a;->a()J

    move-result-wide p1

    .line 12
    iput-wide p1, p0, Landroidx/compose/foundation/text/modifiers/j;->h:J

    const/4 p1, 0x0

    int-to-long p2, p1

    const/16 p4, 0x20

    shl-long p4, p2, p4

    const-wide p6, 0xffffffffL

    and-long/2addr p2, p6

    or-long/2addr p2, p4

    .line 13
    iput-wide p2, p0, Landroidx/compose/foundation/text/modifiers/j;->l:J

    .line 14
    sget-object p2, Landroidx/compose/ui/unit/c;->b:Landroidx/compose/ui/unit/c$a;

    invoke-virtual {p2, p1, p1}, Landroidx/compose/ui/unit/c$a;->c(II)J

    move-result-wide p1

    iput-wide p1, p0, Landroidx/compose/foundation/text/modifiers/j;->p:J

    const/4 p1, -0x1

    .line 15
    iput p1, p0, Landroidx/compose/foundation/text/modifiers/j;->q:I

    .line 16
    iput p1, p0, Landroidx/compose/foundation/text/modifiers/j;->r:I

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/font/y$b;IZIIILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 8

    .prologue
    and-int/lit8 v0, p8, 0x8

    if-eqz v0, :cond_0

    .line 17
    sget-object p4, Landroidx/compose/ui/text/style/z;->b:Landroidx/compose/ui/text/style/z$a;

    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    invoke-static {}, Landroidx/compose/ui/text/style/z;->a()I

    move-result p4

    :cond_0
    move v4, p4

    and-int/lit8 p4, p8, 0x10

    const/4 v0, 0x1

    if-eqz p4, :cond_1

    move v5, v0

    goto :goto_0

    :cond_1
    move v5, p5

    :goto_0
    and-int/lit8 p4, p8, 0x20

    if-eqz p4, :cond_2

    const p6, 0x7fffffff

    :cond_2
    move v6, p6

    and-int/lit8 p4, p8, 0x40

    if-eqz p4, :cond_3

    move v7, v0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v0, p0

    goto :goto_1

    :cond_3
    move v7, p7

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    .line 19
    :goto_1
    invoke-direct/range {v0 .. v7}, Landroidx/compose/foundation/text/modifiers/j;-><init>(Ljava/lang/String;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/font/y$b;IZII)V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/font/y$b;IZIILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p7}, Landroidx/compose/foundation/text/modifiers/j;-><init>(Ljava/lang/String;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/font/y$b;IZII)V

    return-void
.end method

.method public static synthetic d()V
    .locals 0
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method private final k()V
    .locals 8

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Landroidx/compose/foundation/text/modifiers/j;->j:Landroidx/compose/ui/text/o0;

    .line 4
    iput-object v0, p0, Landroidx/compose/foundation/text/modifiers/j;->n:Landroidx/compose/ui/text/r0;

    .line 6
    iput-object v0, p0, Landroidx/compose/foundation/text/modifiers/j;->o:Landroidx/compose/ui/unit/x;

    .line 8
    const/4 v0, -0x1

    .line 9
    iput v0, p0, Landroidx/compose/foundation/text/modifiers/j;->q:I

    .line 11
    iput v0, p0, Landroidx/compose/foundation/text/modifiers/j;->r:I

    .line 13
    sget-object v0, Landroidx/compose/ui/unit/c;->b:Landroidx/compose/ui/unit/c$a;

    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-virtual {v0, v1, v1}, Landroidx/compose/ui/unit/c$a;->c(II)J

    .line 19
    move-result-wide v2

    .line 20
    iput-wide v2, p0, Landroidx/compose/foundation/text/modifiers/j;->p:J

    .line 22
    int-to-long v2, v1

    .line 23
    const/16 v0, 0x20

    .line 25
    shl-long v4, v2, v0

    .line 27
    const-wide v6, 0xffffffffL

    .line 32
    and-long/2addr v2, v6

    .line 33
    or-long/2addr v2, v4

    .line 34
    iput-wide v2, p0, Landroidx/compose/foundation/text/modifiers/j;->l:J

    .line 36
    iput-boolean v1, p0, Landroidx/compose/foundation/text/modifiers/j;->k:Z

    .line 38
    return-void
.end method

.method private final n(JLandroidx/compose/ui/unit/x;)Z
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/j;->j:Landroidx/compose/ui/text/o0;

    .line 3
    const/4 v1, 0x1

    .line 4
    if-nez v0, :cond_0

    .line 6
    return v1

    .line 7
    :cond_0
    iget-object v2, p0, Landroidx/compose/foundation/text/modifiers/j;->n:Landroidx/compose/ui/text/r0;

    .line 9
    if-nez v2, :cond_1

    .line 11
    return v1

    .line 12
    :cond_1
    invoke-interface {v2}, Landroidx/compose/ui/text/r0;->a()Z

    .line 15
    move-result v2

    .line 16
    if-eqz v2, :cond_2

    .line 18
    return v1

    .line 19
    :cond_2
    iget-object v2, p0, Landroidx/compose/foundation/text/modifiers/j;->o:Landroidx/compose/ui/unit/x;

    .line 21
    if-eq p3, v2, :cond_3

    .line 23
    return v1

    .line 24
    :cond_3
    iget-wide v2, p0, Landroidx/compose/foundation/text/modifiers/j;->p:J

    .line 26
    invoke-static {p1, p2, v2, v3}, Landroidx/compose/ui/unit/c;->g(JJ)Z

    .line 29
    move-result p3

    .line 30
    const/4 v2, 0x0

    .line 31
    if-eqz p3, :cond_4

    .line 33
    return v2

    .line 34
    :cond_4
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/c;->p(J)I

    .line 37
    move-result p3

    .line 38
    iget-wide v3, p0, Landroidx/compose/foundation/text/modifiers/j;->p:J

    .line 40
    invoke-static {v3, v4}, Landroidx/compose/ui/unit/c;->p(J)I

    .line 43
    move-result v3

    .line 44
    if-eq p3, v3, :cond_5

    .line 46
    return v1

    .line 47
    :cond_5
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/c;->r(J)I

    .line 50
    move-result p3

    .line 51
    iget-wide v3, p0, Landroidx/compose/foundation/text/modifiers/j;->p:J

    .line 53
    invoke-static {v3, v4}, Landroidx/compose/ui/unit/c;->r(J)I

    .line 56
    move-result v3

    .line 57
    if-eq p3, v3, :cond_6

    .line 59
    return v1

    .line 60
    :cond_6
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/c;->o(J)I

    .line 63
    move-result p1

    .line 64
    int-to-float p1, p1

    .line 65
    invoke-interface {v0}, Landroidx/compose/ui/text/o0;->getHeight()F

    .line 68
    move-result p2

    .line 69
    cmpg-float p1, p1, p2

    .line 71
    if-ltz p1, :cond_8

    .line 73
    invoke-interface {v0}, Landroidx/compose/ui/text/o0;->z()Z

    .line 76
    move-result p1

    .line 77
    if-eqz p1, :cond_7

    .line 79
    goto :goto_0

    .line 80
    :cond_7
    return v2

    .line 81
    :cond_8
    :goto_0
    return v1
.end method

.method private final o(J)V
    .locals 3

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/foundation/text/modifiers/j;->s:J

    .line 3
    const/4 v2, 0x2

    .line 4
    shl-long/2addr v0, v2

    .line 5
    or-long/2addr p1, v0

    .line 6
    iput-wide p1, p0, Landroidx/compose/foundation/text/modifiers/j;->s:J

    .line 8
    return-void
.end method

.method private final s(Landroidx/compose/ui/unit/x;)Landroidx/compose/ui/text/r0;
    .locals 9

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/j;->n:Landroidx/compose/ui/text/r0;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v1, p0, Landroidx/compose/foundation/text/modifiers/j;->o:Landroidx/compose/ui/unit/x;

    .line 7
    if-ne p1, v1, :cond_0

    .line 9
    invoke-interface {v0}, Landroidx/compose/ui/text/r0;->a()Z

    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_1

    .line 15
    :cond_0
    iput-object p1, p0, Landroidx/compose/foundation/text/modifiers/j;->o:Landroidx/compose/ui/unit/x;

    .line 17
    iget-object v3, p0, Landroidx/compose/foundation/text/modifiers/j;->a:Ljava/lang/String;

    .line 19
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/j;->b:Landroidx/compose/ui/text/v4;

    .line 21
    invoke-static {v0, p1}, Landroidx/compose/ui/text/w4;->d(Landroidx/compose/ui/text/v4;Landroidx/compose/ui/unit/x;)Landroidx/compose/ui/text/v4;

    .line 24
    move-result-object v4

    .line 25
    sget-object v5, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 27
    iget-object v8, p0, Landroidx/compose/foundation/text/modifiers/j;->i:Landroidx/compose/ui/unit/e;

    .line 29
    invoke-static {v8}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 32
    iget-object v7, p0, Landroidx/compose/foundation/text/modifiers/j;->c:Landroidx/compose/ui/text/font/y$b;

    .line 34
    new-instance v2, Landroidx/compose/ui/text/platform/h;

    .line 36
    move-object v6, v5

    .line 37
    invoke-direct/range {v2 .. v8}, Landroidx/compose/ui/text/platform/h;-><init>(Ljava/lang/String;Landroidx/compose/ui/text/v4;Ljava/util/List;Ljava/util/List;Landroidx/compose/ui/text/font/y$b;Landroidx/compose/ui/unit/e;)V

    .line 40
    move-object v0, v2

    .line 41
    :cond_1
    iput-object v0, p0, Landroidx/compose/foundation/text/modifiers/j;->n:Landroidx/compose/ui/text/r0;

    .line 43
    return-object v0
.end method

.method private final x(JLandroidx/compose/ui/unit/x;Landroidx/compose/ui/text/v4;)J
    .locals 6

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/text/modifiers/d;->h:Landroidx/compose/foundation/text/modifiers/d$a;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/modifiers/j;->m:Landroidx/compose/foundation/text/modifiers/d;

    .line 5
    iget-object v4, p0, Landroidx/compose/foundation/text/modifiers/j;->i:Landroidx/compose/ui/unit/e;

    .line 7
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 10
    iget-object v5, p0, Landroidx/compose/foundation/text/modifiers/j;->c:Landroidx/compose/ui/text/font/y$b;

    .line 12
    move-object v2, p3

    .line 13
    move-object v3, p4

    .line 14
    invoke-virtual/range {v0 .. v5}, Landroidx/compose/foundation/text/modifiers/d$a;->a(Landroidx/compose/foundation/text/modifiers/d;Landroidx/compose/ui/unit/x;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;)Landroidx/compose/foundation/text/modifiers/d;

    .line 17
    move-result-object p3

    .line 18
    iput-object p3, p0, Landroidx/compose/foundation/text/modifiers/j;->m:Landroidx/compose/foundation/text/modifiers/d;

    .line 20
    iget p4, p0, Landroidx/compose/foundation/text/modifiers/j;->g:I

    .line 22
    invoke-virtual {p3, p1, p2, p4}, Landroidx/compose/foundation/text/modifiers/d;->c(JI)J

    .line 25
    move-result-wide p1

    .line 26
    return-wide p1
.end method

.method static synthetic y(Landroidx/compose/foundation/text/modifiers/j;JLandroidx/compose/ui/unit/x;Landroidx/compose/ui/text/v4;ILjava/lang/Object;)J
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p5, p5, 0x4

    .line 3
    if-eqz p5, :cond_0

    .line 5
    iget-object p4, p0, Landroidx/compose/foundation/text/modifiers/j;->b:Landroidx/compose/ui/text/v4;

    .line 7
    :cond_0
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/text/modifiers/j;->x(JLandroidx/compose/ui/unit/x;Landroidx/compose/ui/text/v4;)J

    .line 10
    move-result-wide p0

    .line 11
    return-wide p0
.end method


# virtual methods
.method public final a()Landroidx/compose/ui/unit/e;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/j;->i:Landroidx/compose/ui/unit/e;

    .line 3
    return-object v0
.end method

.method public final b()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/text/modifiers/j;->k:Z

    .line 3
    return v0
.end method

.method public final c()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/foundation/text/modifiers/j;->s:J

    .line 3
    return-wide v0
.end method

.method public final e()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/foundation/text/modifiers/j;->l:J

    .line 3
    return-wide v0
.end method

.method public final f()Lkotlin/Unit;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/j;->n:Landroidx/compose/ui/text/r0;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0}, Landroidx/compose/ui/text/r0;->a()Z

    .line 8
    :cond_0
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    return-object v0
.end method

.method public final g()Landroidx/compose/ui/text/o0;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/j;->j:Landroidx/compose/ui/text/o0;

    .line 3
    return-object v0
.end method

.method public final h(ILandroidx/compose/ui/unit/x;)I
    .locals 9
    .param p2    # Landroidx/compose/ui/unit/x;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/text/modifiers/j;->q:I

    .line 3
    iget v1, p0, Landroidx/compose/foundation/text/modifiers/j;->r:I

    .line 5
    if-ne p1, v0, :cond_0

    .line 7
    const/4 v2, -0x1

    .line 8
    if-eq v0, v2, :cond_0

    .line 10
    return v1

    .line 11
    :cond_0
    const v0, 0x7fffffff

    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-static {v1, p1, v1, v0}, Landroidx/compose/ui/unit/d;->a(IIII)J

    .line 18
    move-result-wide v3

    .line 19
    iget v0, p0, Landroidx/compose/foundation/text/modifiers/j;->g:I

    .line 21
    const/4 v1, 0x1

    .line 22
    if-le v0, v1, :cond_1

    .line 24
    const/4 v7, 0x4

    .line 25
    const/4 v8, 0x0

    .line 26
    const/4 v6, 0x0

    .line 27
    move-object v2, p0

    .line 28
    move-object v5, p2

    .line 29
    invoke-static/range {v2 .. v8}, Landroidx/compose/foundation/text/modifiers/j;->y(Landroidx/compose/foundation/text/modifiers/j;JLandroidx/compose/ui/unit/x;Landroidx/compose/ui/text/v4;ILjava/lang/Object;)J

    .line 32
    move-result-wide v3

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    move-object v2, p0

    .line 35
    move-object v5, p2

    .line 36
    :goto_0
    invoke-virtual {p0, v3, v4, v5}, Landroidx/compose/foundation/text/modifiers/j;->i(JLandroidx/compose/ui/unit/x;)Landroidx/compose/ui/text/o0;

    .line 39
    move-result-object p2

    .line 40
    check-cast p2, Landroidx/compose/ui/text/c;

    .line 42
    invoke-virtual {p2}, Landroidx/compose/ui/text/c;->getHeight()F

    .line 45
    move-result p2

    .line 46
    invoke-static {p2}, Landroidx/compose/foundation/text/q6;->a(F)I

    .line 49
    move-result p2

    .line 50
    invoke-static {v3, v4}, Landroidx/compose/ui/unit/c;->q(J)I

    .line 53
    move-result v0

    .line 54
    if-ge p2, v0, :cond_2

    .line 56
    move p2, v0

    .line 57
    :cond_2
    iput p1, v2, Landroidx/compose/foundation/text/modifiers/j;->q:I

    .line 59
    iput p2, v2, Landroidx/compose/foundation/text/modifiers/j;->r:I

    .line 61
    return p2
.end method

.method public final i(JLandroidx/compose/ui/unit/x;)Landroidx/compose/ui/text/o0;
    .locals 3
    .param p3    # Landroidx/compose/ui/unit/x;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p3}, Landroidx/compose/foundation/text/modifiers/j;->s(Landroidx/compose/ui/unit/x;)Landroidx/compose/ui/text/r0;

    .line 4
    move-result-object p3

    .line 5
    iget-boolean v0, p0, Landroidx/compose/foundation/text/modifiers/j;->e:Z

    .line 7
    iget v1, p0, Landroidx/compose/foundation/text/modifiers/j;->d:I

    .line 9
    invoke-interface {p3}, Landroidx/compose/ui/text/r0;->e()F

    .line 12
    move-result v2

    .line 13
    invoke-static {p1, p2, v0, v1, v2}, Landroidx/compose/foundation/text/modifiers/c;->a(JZIF)J

    .line 16
    move-result-wide p1

    .line 17
    iget-boolean v0, p0, Landroidx/compose/foundation/text/modifiers/j;->e:Z

    .line 19
    iget v1, p0, Landroidx/compose/foundation/text/modifiers/j;->d:I

    .line 21
    iget v2, p0, Landroidx/compose/foundation/text/modifiers/j;->f:I

    .line 23
    invoke-static {v0, v1, v2}, Landroidx/compose/foundation/text/modifiers/c;->b(ZII)I

    .line 26
    move-result v0

    .line 27
    iget v1, p0, Landroidx/compose/foundation/text/modifiers/j;->d:I

    .line 29
    invoke-static {p3, v0, v1, p1, p2}, Landroidx/compose/ui/text/platform/j;->b(Landroidx/compose/ui/text/r0;IIJ)Landroidx/compose/ui/text/o0;

    .line 32
    move-result-object p1

    .line 33
    return-object p1
.end method

.method public final j(JLandroidx/compose/ui/unit/x;)Z
    .locals 12
    .param p3    # Landroidx/compose/ui/unit/x;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/text/modifiers/b;->b:Landroidx/compose/foundation/text/modifiers/b$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/foundation/text/modifiers/b;->a()J

    .line 9
    move-result-wide v0

    .line 10
    invoke-direct {p0, v0, v1}, Landroidx/compose/foundation/text/modifiers/j;->o(J)V

    .line 13
    iget v0, p0, Landroidx/compose/foundation/text/modifiers/j;->g:I

    .line 15
    const/4 v1, 0x1

    .line 16
    if-le v0, v1, :cond_0

    .line 18
    const/4 v8, 0x0

    .line 19
    const/4 v6, 0x0

    .line 20
    const/4 v7, 0x4

    .line 21
    move-object v2, p0

    .line 22
    move-wide v3, p1

    .line 23
    move-object v5, p3

    .line 24
    invoke-static/range {v2 .. v8}, Landroidx/compose/foundation/text/modifiers/j;->y(Landroidx/compose/foundation/text/modifiers/j;JLandroidx/compose/ui/unit/x;Landroidx/compose/ui/text/v4;ILjava/lang/Object;)J

    .line 27
    move-result-wide p1

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    move-object v2, p0

    .line 30
    move-wide v3, p1

    .line 31
    move-object v5, p3

    .line 32
    :goto_0
    invoke-direct {p0, p1, p2, v5}, Landroidx/compose/foundation/text/modifiers/j;->n(JLandroidx/compose/ui/unit/x;)Z

    .line 35
    move-result p3

    .line 36
    const/4 v0, 0x0

    .line 37
    const-wide v3, 0xffffffffL

    .line 42
    const/16 v6, 0x20

    .line 44
    if-nez p3, :cond_5

    .line 46
    iget-wide v7, v2, Landroidx/compose/foundation/text/modifiers/j;->p:J

    .line 48
    invoke-static {p1, p2, v7, v8}, Landroidx/compose/ui/unit/c;->g(JJ)Z

    .line 51
    move-result p3

    .line 52
    if-nez p3, :cond_4

    .line 54
    iget-object p3, v2, Landroidx/compose/foundation/text/modifiers/j;->j:Landroidx/compose/ui/text/o0;

    .line 56
    invoke-static {p3}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 59
    invoke-interface {p3}, Landroidx/compose/ui/text/o0;->e()F

    .line 62
    move-result v5

    .line 63
    invoke-interface {p3}, Landroidx/compose/ui/text/o0;->getWidth()F

    .line 66
    move-result v7

    .line 67
    invoke-static {v5, v7}, Ljava/lang/Math;->min(FF)F

    .line 70
    move-result v5

    .line 71
    invoke-static {v5}, Landroidx/compose/foundation/text/q6;->a(F)I

    .line 74
    move-result v5

    .line 75
    invoke-interface {p3}, Landroidx/compose/ui/text/o0;->getHeight()F

    .line 78
    move-result v7

    .line 79
    invoke-static {v7}, Landroidx/compose/foundation/text/q6;->a(F)I

    .line 82
    move-result v7

    .line 83
    int-to-long v8, v5

    .line 84
    shl-long/2addr v8, v6

    .line 85
    int-to-long v10, v7

    .line 86
    and-long/2addr v10, v3

    .line 87
    or-long v7, v8, v10

    .line 89
    invoke-static {p1, p2, v7, v8}, Landroidx/compose/ui/unit/d;->f(JJ)J

    .line 92
    move-result-wide v7

    .line 93
    iput-wide v7, v2, Landroidx/compose/foundation/text/modifiers/j;->l:J

    .line 95
    iget v5, v2, Landroidx/compose/foundation/text/modifiers/j;->d:I

    .line 97
    sget-object v9, Landroidx/compose/ui/text/style/z;->b:Landroidx/compose/ui/text/style/z$a;

    .line 99
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 102
    invoke-static {}, Landroidx/compose/ui/text/style/z;->e()I

    .line 105
    move-result v9

    .line 106
    if-ne v5, v9, :cond_1

    .line 108
    goto :goto_1

    .line 109
    :cond_1
    shr-long v5, v7, v6

    .line 111
    long-to-int v5, v5

    .line 112
    int-to-float v5, v5

    .line 113
    invoke-interface {p3}, Landroidx/compose/ui/text/o0;->getWidth()F

    .line 116
    move-result v6

    .line 117
    cmpg-float v5, v5, v6

    .line 119
    if-ltz v5, :cond_3

    .line 121
    and-long/2addr v3, v7

    .line 122
    long-to-int v3, v3

    .line 123
    int-to-float v3, v3

    .line 124
    invoke-interface {p3}, Landroidx/compose/ui/text/o0;->getHeight()F

    .line 127
    move-result p3

    .line 128
    cmpg-float p3, v3, p3

    .line 130
    if-gez p3, :cond_2

    .line 132
    goto :goto_2

    .line 133
    :cond_2
    :goto_1
    move v1, v0

    .line 134
    :cond_3
    :goto_2
    iput-boolean v1, v2, Landroidx/compose/foundation/text/modifiers/j;->k:Z

    .line 136
    iput-wide p1, v2, Landroidx/compose/foundation/text/modifiers/j;->p:J

    .line 138
    :cond_4
    return v0

    .line 139
    :cond_5
    invoke-virtual {p0, p1, p2, v5}, Landroidx/compose/foundation/text/modifiers/j;->i(JLandroidx/compose/ui/unit/x;)Landroidx/compose/ui/text/o0;

    .line 142
    move-result-object p3

    .line 143
    iput-wide p1, v2, Landroidx/compose/foundation/text/modifiers/j;->p:J

    .line 145
    move-object v5, p3

    .line 146
    check-cast v5, Landroidx/compose/ui/text/c;

    .line 148
    invoke-virtual {v5}, Landroidx/compose/ui/text/c;->getWidth()F

    .line 151
    move-result v7

    .line 152
    invoke-static {v7}, Landroidx/compose/foundation/text/q6;->a(F)I

    .line 155
    move-result v7

    .line 156
    invoke-virtual {v5}, Landroidx/compose/ui/text/c;->getHeight()F

    .line 159
    move-result v8

    .line 160
    invoke-static {v8}, Landroidx/compose/foundation/text/q6;->a(F)I

    .line 163
    move-result v8

    .line 164
    int-to-long v9, v7

    .line 165
    shl-long/2addr v9, v6

    .line 166
    int-to-long v7, v8

    .line 167
    and-long/2addr v7, v3

    .line 168
    or-long/2addr v7, v9

    .line 169
    invoke-static {p1, p2, v7, v8}, Landroidx/compose/ui/unit/d;->f(JJ)J

    .line 172
    move-result-wide p1

    .line 173
    iput-wide p1, v2, Landroidx/compose/foundation/text/modifiers/j;->l:J

    .line 175
    iget v7, v2, Landroidx/compose/foundation/text/modifiers/j;->d:I

    .line 177
    sget-object v8, Landroidx/compose/ui/text/style/z;->b:Landroidx/compose/ui/text/style/z$a;

    .line 179
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 182
    invoke-static {}, Landroidx/compose/ui/text/style/z;->e()I

    .line 185
    move-result v8

    .line 186
    if-ne v7, v8, :cond_6

    .line 188
    goto :goto_3

    .line 189
    :cond_6
    shr-long v6, p1, v6

    .line 191
    long-to-int v6, v6

    .line 192
    int-to-float v6, v6

    .line 193
    invoke-virtual {v5}, Landroidx/compose/ui/text/c;->getWidth()F

    .line 196
    move-result v7

    .line 197
    cmpg-float v6, v6, v7

    .line 199
    if-ltz v6, :cond_7

    .line 201
    and-long/2addr p1, v3

    .line 202
    long-to-int p1, p1

    .line 203
    int-to-float p1, p1

    .line 204
    invoke-virtual {v5}, Landroidx/compose/ui/text/c;->getHeight()F

    .line 207
    move-result p2

    .line 208
    cmpg-float p1, p1, p2

    .line 210
    if-gez p1, :cond_8

    .line 212
    :cond_7
    move v0, v1

    .line 213
    :cond_8
    :goto_3
    iput-boolean v0, v2, Landroidx/compose/foundation/text/modifiers/j;->k:Z

    .line 215
    iput-object p3, v2, Landroidx/compose/foundation/text/modifiers/j;->j:Landroidx/compose/ui/text/o0;

    .line 217
    return v1
.end method

.method public final l(Landroidx/compose/ui/unit/x;)I
    .locals 0
    .param p1    # Landroidx/compose/ui/unit/x;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/modifiers/j;->s(Landroidx/compose/ui/unit/x;)Landroidx/compose/ui/text/r0;

    .line 4
    move-result-object p1

    .line 5
    invoke-interface {p1}, Landroidx/compose/ui/text/r0;->e()F

    .line 8
    move-result p1

    .line 9
    invoke-static {p1}, Landroidx/compose/foundation/text/q6;->a(F)I

    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public final m(Landroidx/compose/ui/unit/x;)I
    .locals 0
    .param p1    # Landroidx/compose/ui/unit/x;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/modifiers/j;->s(Landroidx/compose/ui/unit/x;)Landroidx/compose/ui/text/r0;

    .line 4
    move-result-object p1

    .line 5
    invoke-interface {p1}, Landroidx/compose/ui/text/r0;->b()F

    .line 8
    move-result p1

    .line 9
    invoke-static {p1}, Landroidx/compose/foundation/text/q6;->a(F)I

    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public final p(Landroidx/compose/ui/unit/e;)V
    .locals 5
    .param p1    # Landroidx/compose/ui/unit/e;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/j;->i:Landroidx/compose/ui/unit/e;

    .line 3
    if-eqz p1, :cond_0

    .line 5
    invoke-static {p1}, Landroidx/compose/foundation/text/modifiers/a;->e(Landroidx/compose/ui/unit/e;)J

    .line 8
    move-result-wide v1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    sget-object v1, Landroidx/compose/foundation/text/modifiers/a;->b:Landroidx/compose/foundation/text/modifiers/a$a;

    .line 12
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    invoke-static {}, Landroidx/compose/foundation/text/modifiers/a;->a()J

    .line 18
    move-result-wide v1

    .line 19
    :goto_0
    if-nez v0, :cond_1

    .line 21
    iput-object p1, p0, Landroidx/compose/foundation/text/modifiers/j;->i:Landroidx/compose/ui/unit/e;

    .line 23
    iput-wide v1, p0, Landroidx/compose/foundation/text/modifiers/j;->h:J

    .line 25
    return-void

    .line 26
    :cond_1
    if-eqz p1, :cond_3

    .line 28
    iget-wide v3, p0, Landroidx/compose/foundation/text/modifiers/j;->h:J

    .line 30
    invoke-static {v3, v4, v1, v2}, Landroidx/compose/foundation/text/modifiers/a;->g(JJ)Z

    .line 33
    move-result v0

    .line 34
    if-nez v0, :cond_2

    .line 36
    goto :goto_1

    .line 37
    :cond_2
    return-void

    .line 38
    :cond_3
    :goto_1
    iput-object p1, p0, Landroidx/compose/foundation/text/modifiers/j;->i:Landroidx/compose/ui/unit/e;

    .line 40
    iput-wide v1, p0, Landroidx/compose/foundation/text/modifiers/j;->h:J

    .line 42
    sget-object p1, Landroidx/compose/foundation/text/modifiers/b;->b:Landroidx/compose/foundation/text/modifiers/b$a;

    .line 44
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 47
    invoke-static {}, Landroidx/compose/foundation/text/modifiers/b;->b()J

    .line 50
    move-result-wide v0

    .line 51
    invoke-direct {p0, v0, v1}, Landroidx/compose/foundation/text/modifiers/j;->o(J)V

    .line 54
    invoke-direct {p0}, Landroidx/compose/foundation/text/modifiers/j;->k()V

    .line 57
    return-void
.end method

.method public final q(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/foundation/text/modifiers/j;->k:Z

    .line 3
    return-void
.end method

.method public final r(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/foundation/text/modifiers/j;->s:J

    .line 3
    return-void
.end method

.method public final t(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/foundation/text/modifiers/j;->l:J

    .line 3
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 4
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "ParagraphLayoutCache(paragraph="

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Landroidx/compose/foundation/text/modifiers/j;->j:Landroidx/compose/ui/text/o0;

    .line 10
    if-eqz v1, :cond_0

    .line 12
    const-string v1, "<paragraph>"

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const-string v1, "null"

    .line 17
    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    const-string v1, ", lastDensity="

    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    iget-wide v1, p0, Landroidx/compose/foundation/text/modifiers/j;->h:J

    .line 27
    invoke-static {v1, v2}, Landroidx/compose/foundation/text/modifiers/a;->k(J)Ljava/lang/String;

    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 34
    const-string v1, ", history="

    .line 36
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    iget-wide v1, p0, Landroidx/compose/foundation/text/modifiers/j;->s:J

    .line 41
    const-string v3, ", constraints=$)"

    .line 43
    invoke-static {v0, v1, v2, v3}, Landroid/support/v4/media/session/b;->a(Ljava/lang/StringBuilder;JLjava/lang/String;)Ljava/lang/String;

    .line 46
    move-result-object v0

    .line 47
    return-object v0
.end method

.method public final u(Landroidx/compose/ui/text/o0;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/text/o0;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/modifiers/j;->j:Landroidx/compose/ui/text/o0;

    .line 3
    return-void
.end method

.method public final v(Landroidx/compose/ui/text/v4;)Landroidx/compose/ui/text/m4;
    .locals 19
    .param p1    # Landroidx/compose/ui/text/v4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v9, v0, Landroidx/compose/foundation/text/modifiers/j;->o:Landroidx/compose/ui/unit/x;

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v9, :cond_0

    .line 8
    return-object v1

    .line 9
    :cond_0
    iget-object v6, v0, Landroidx/compose/foundation/text/modifiers/j;->i:Landroidx/compose/ui/unit/e;

    .line 11
    if-nez v6, :cond_1

    .line 13
    return-object v1

    .line 14
    :cond_1
    new-instance v2, Landroidx/compose/ui/text/f;

    .line 16
    iget-object v3, v0, Landroidx/compose/foundation/text/modifiers/j;->a:Ljava/lang/String;

    .line 18
    const/4 v4, 0x2

    .line 19
    invoke-direct {v2, v3, v1, v4, v1}, Landroidx/compose/ui/text/f;-><init>(Ljava/lang/String;Ljava/util/List;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 22
    iget-object v3, v0, Landroidx/compose/foundation/text/modifiers/j;->j:Landroidx/compose/ui/text/o0;

    .line 24
    if-nez v3, :cond_2

    .line 26
    return-object v1

    .line 27
    :cond_2
    iget-object v3, v0, Landroidx/compose/foundation/text/modifiers/j;->n:Landroidx/compose/ui/text/r0;

    .line 29
    if-nez v3, :cond_3

    .line 31
    return-object v1

    .line 32
    :cond_3
    iget-wide v3, v0, Landroidx/compose/foundation/text/modifiers/j;->p:J

    .line 34
    const-wide v7, -0x1fffffffdL

    .line 39
    and-long v11, v3, v7

    .line 41
    new-instance v17, Landroidx/compose/ui/text/m4;

    .line 43
    new-instance v14, Landroidx/compose/ui/text/l4;

    .line 45
    sget-object v4, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 47
    iget v5, v0, Landroidx/compose/foundation/text/modifiers/j;->f:I

    .line 49
    move-object v8, v6

    .line 50
    iget-boolean v6, v0, Landroidx/compose/foundation/text/modifiers/j;->e:Z

    .line 52
    iget v7, v0, Landroidx/compose/foundation/text/modifiers/j;->d:I

    .line 54
    iget-object v10, v0, Landroidx/compose/foundation/text/modifiers/j;->c:Landroidx/compose/ui/text/font/y$b;

    .line 56
    const/4 v13, 0x0

    .line 57
    move-object/from16 v3, p1

    .line 59
    move-object v1, v14

    .line 60
    invoke-direct/range {v1 .. v13}, Landroidx/compose/ui/text/l4;-><init>(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;Ljava/util/List;IZILandroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;Landroidx/compose/ui/text/font/y$b;JLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 63
    move-object v7, v10

    .line 64
    new-instance v15, Landroidx/compose/ui/text/g0;

    .line 66
    move-object v3, v2

    .line 67
    new-instance v2, Landroidx/compose/ui/text/j0;

    .line 69
    move-object v5, v4

    .line 70
    move-object v6, v8

    .line 71
    move-object/from16 v4, p1

    .line 73
    invoke-direct/range {v2 .. v7}, Landroidx/compose/ui/text/j0;-><init>(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;Ljava/util/List;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;)V

    .line 76
    iget v14, v0, Landroidx/compose/foundation/text/modifiers/j;->f:I

    .line 78
    move-object v10, v15

    .line 79
    iget v15, v0, Landroidx/compose/foundation/text/modifiers/j;->d:I

    .line 81
    const/16 v16, 0x0

    .line 83
    move-wide v12, v11

    .line 84
    move-object v11, v2

    .line 85
    invoke-direct/range {v10 .. v16}, Landroidx/compose/ui/text/g0;-><init>(Landroidx/compose/ui/text/j0;JIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 88
    iget-wide v2, v0, Landroidx/compose/foundation/text/modifiers/j;->l:J

    .line 90
    const/16 v18, 0x0

    .line 92
    move-object v14, v1

    .line 93
    move-object v15, v10

    .line 94
    move-object/from16 v13, v17

    .line 96
    move-wide/from16 v16, v2

    .line 98
    invoke-direct/range {v13 .. v18}, Landroidx/compose/ui/text/m4;-><init>(Landroidx/compose/ui/text/l4;Landroidx/compose/ui/text/g0;JLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 101
    return-object v13
.end method

.method public final w(Ljava/lang/String;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/font/y$b;IZII)V
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/text/v4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/text/font/y$b;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/modifiers/j;->a:Ljava/lang/String;

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/text/modifiers/j;->b:Landroidx/compose/ui/text/v4;

    .line 5
    iput-object p3, p0, Landroidx/compose/foundation/text/modifiers/j;->c:Landroidx/compose/ui/text/font/y$b;

    .line 7
    iput p4, p0, Landroidx/compose/foundation/text/modifiers/j;->d:I

    .line 9
    iput-boolean p5, p0, Landroidx/compose/foundation/text/modifiers/j;->e:Z

    .line 11
    iput p6, p0, Landroidx/compose/foundation/text/modifiers/j;->f:I

    .line 13
    iput p7, p0, Landroidx/compose/foundation/text/modifiers/j;->g:I

    .line 15
    sget-object p1, Landroidx/compose/foundation/text/modifiers/b;->b:Landroidx/compose/foundation/text/modifiers/b$a;

    .line 17
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    invoke-static {}, Landroidx/compose/foundation/text/modifiers/b;->c()J

    .line 23
    move-result-wide p1

    .line 24
    invoke-direct {p0, p1, p2}, Landroidx/compose/foundation/text/modifiers/j;->o(J)V

    .line 27
    invoke-direct {p0}, Landroidx/compose/foundation/text/modifiers/j;->k()V

    .line 30
    return-void
.end method
