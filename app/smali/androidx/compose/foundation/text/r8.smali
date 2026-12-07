.class public final Landroidx/compose/foundation/text/r8;
.super Ljava/lang/Object;
.source "TextLayoutResultProxy.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTextLayoutResultProxy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextLayoutResultProxy.kt\nandroidx/compose/foundation/text/TextLayoutResultProxy\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,133:1\n30#2:134\n53#3,3:135\n70#3:139\n70#3:142\n60#3:145\n60#3:148\n69#4:138\n69#4:141\n65#4:144\n65#4:147\n23#5:140\n23#5:143\n23#5:146\n23#5:149\n1#6:150\n*S KotlinDebug\n*F\n+ 1 TextLayoutResultProxy.kt\nandroidx/compose/foundation/text/TextLayoutResultProxy\n*L\n60#1:134\n60#1:135,3\n61#1:139\n75#1:142\n76#1:145\n77#1:148\n61#1:138\n75#1:141\n76#1:144\n77#1:147\n61#1:140\n75#1:143\n76#1:146\n77#1:149\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0017\u0008\u0001\u0018\u00002\u00020\u0001B\'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\u0008\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0013\u0010\n\u001a\u00020\t*\u00020\tH\u0002\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000c\u001a\u00020\t2\u0008\u0008\u0002\u0010\u000e\u001a\u00020\r\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u000f2\u0008\u0008\u0002\u0010\u0017\u001a\u00020\r\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\t\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\tH\u0000\u00a2\u0006\u0004\u0008\u001d\u0010\u000bJ\u0017\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\tH\u0000\u00a2\u0006\u0004\u0008\u001e\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\n\u0010\u001f\u001a\u0004\u0008 \u0010!R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\"\u0010#\u001a\u0004\u0008$\u0010%\"\u0004\u0008&\u0010\'R$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008$\u0010#\u001a\u0004\u0008\"\u0010%\"\u0004\u0008(\u0010\'\u00a8\u0006)"
    }
    d2 = {
        "Landroidx/compose/foundation/text/r8;",
        "",
        "Landroidx/compose/ui/text/m4;",
        "value",
        "Landroidx/compose/ui/layout/j0;",
        "innerTextFieldCoordinates",
        "decorationBoxCoordinates",
        "<init>",
        "(Landroidx/compose/ui/text/m4;Landroidx/compose/ui/layout/j0;Landroidx/compose/ui/layout/j0;)V",
        "Lo0/g;",
        "a",
        "(J)J",
        "position",
        "",
        "coerceInVisibleBounds",
        "",
        "g",
        "(JZ)I",
        "",
        "vertical",
        "f",
        "(F)I",
        "lineIndex",
        "visibleEnd",
        "d",
        "(IZ)I",
        "offset",
        "j",
        "(J)Z",
        "m",
        "n",
        "Landroidx/compose/ui/text/m4;",
        "i",
        "()Landroidx/compose/ui/text/m4;",
        "b",
        "Landroidx/compose/ui/layout/j0;",
        "c",
        "()Landroidx/compose/ui/layout/j0;",
        "l",
        "(Landroidx/compose/ui/layout/j0;)V",
        "k",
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
        "SMAP\nTextLayoutResultProxy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextLayoutResultProxy.kt\nandroidx/compose/foundation/text/TextLayoutResultProxy\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,133:1\n30#2:134\n53#3,3:135\n70#3:139\n70#3:142\n60#3:145\n60#3:148\n69#4:138\n69#4:141\n65#4:144\n65#4:147\n23#5:140\n23#5:143\n23#5:146\n23#5:149\n1#6:150\n*S KotlinDebug\n*F\n+ 1 TextLayoutResultProxy.kt\nandroidx/compose/foundation/text/TextLayoutResultProxy\n*L\n60#1:134\n60#1:135,3\n61#1:139\n75#1:142\n76#1:145\n77#1:148\n61#1:138\n75#1:141\n76#1:144\n77#1:147\n61#1:140\n75#1:143\n76#1:146\n77#1:149\n*E\n"
    }
.end annotation


# static fields
.field public static final d:I = 0x8


# instance fields
.field private final a:Landroidx/compose/ui/text/m4;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private b:Landroidx/compose/ui/layout/j0;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private c:Landroidx/compose/ui/layout/j0;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroidx/compose/ui/text/m4;Landroidx/compose/ui/layout/j0;Landroidx/compose/ui/layout/j0;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/text/m4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/layout/j0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/layout/j0;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Landroidx/compose/foundation/text/r8;->a:Landroidx/compose/ui/text/m4;

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/text/r8;->b:Landroidx/compose/ui/layout/j0;

    .line 4
    iput-object p3, p0, Landroidx/compose/foundation/text/r8;->c:Landroidx/compose/ui/layout/j0;

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/compose/ui/text/m4;Landroidx/compose/ui/layout/j0;Landroidx/compose/ui/layout/j0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 1

    .prologue
    and-int/lit8 p5, p4, 0x2

    const/4 v0, 0x0

    if-eqz p5, :cond_0

    move-object p2, v0

    :cond_0
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_1

    move-object p3, v0

    .line 5
    :cond_1
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/foundation/text/r8;-><init>(Landroidx/compose/ui/text/m4;Landroidx/compose/ui/layout/j0;Landroidx/compose/ui/layout/j0;)V

    return-void
.end method

.method private final a(J)J
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/r8;->b:Landroidx/compose/ui/layout/j0;

    .line 3
    if-eqz v0, :cond_2

    .line 5
    invoke-interface {v0}, Landroidx/compose/ui/layout/j0;->z()Z

    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 11
    iget-object v1, p0, Landroidx/compose/foundation/text/r8;->c:Landroidx/compose/ui/layout/j0;

    .line 13
    const/4 v2, 0x0

    .line 14
    if-eqz v1, :cond_1

    .line 16
    const/4 v3, 0x0

    .line 17
    const/4 v4, 0x2

    .line 18
    invoke-static {v1, v0, v3, v4, v2}, Landroidx/compose/ui/layout/j0;->T(Landroidx/compose/ui/layout/j0;Landroidx/compose/ui/layout/j0;ZILjava/lang/Object;)Lo0/j;

    .line 21
    move-result-object v2

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    sget-object v0, Lo0/j;->e:Lo0/j$a;

    .line 25
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    invoke-static {}, Lo0/j;->a()Lo0/j;

    .line 31
    move-result-object v2

    .line 32
    :cond_1
    :goto_0
    if-nez v2, :cond_3

    .line 34
    :cond_2
    sget-object v0, Lo0/j;->e:Lo0/j$a;

    .line 36
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    invoke-static {}, Lo0/j;->a()Lo0/j;

    .line 42
    move-result-object v2

    .line 43
    :cond_3
    invoke-static {p1, p2, v2}, Landroidx/compose/foundation/text/s8;->a(JLo0/j;)J

    .line 46
    move-result-wide p1

    .line 47
    return-wide p1
.end method

.method public static e(Landroidx/compose/foundation/text/r8;IZILjava/lang/Object;)I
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
    iget-object p0, p0, Landroidx/compose/foundation/text/r8;->a:Landroidx/compose/ui/text/m4;

    .line 8
    invoke-virtual {p0, p1, p2}, Landroidx/compose/ui/text/m4;->p(IZ)I

    .line 11
    move-result p0

    .line 12
    return p0
.end method

.method public static synthetic h(Landroidx/compose/foundation/text/r8;JZILjava/lang/Object;)I
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p4, p4, 0x2

    .line 3
    if-eqz p4, :cond_0

    .line 5
    const/4 p3, 0x1

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/foundation/text/r8;->g(JZ)I

    .line 9
    move-result p0

    .line 10
    return p0
.end method


# virtual methods
.method public final b()Landroidx/compose/ui/layout/j0;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/r8;->c:Landroidx/compose/ui/layout/j0;

    .line 3
    return-object v0
.end method

.method public final c()Landroidx/compose/ui/layout/j0;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/r8;->b:Landroidx/compose/ui/layout/j0;

    .line 3
    return-object v0
.end method

.method public final d(IZ)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/r8;->a:Landroidx/compose/ui/text/m4;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/compose/ui/text/m4;->p(IZ)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final f(F)I
    .locals 6

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 5
    move-result v0

    .line 6
    int-to-long v0, v0

    .line 7
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 10
    move-result p1

    .line 11
    int-to-long v2, p1

    .line 12
    const/16 p1, 0x20

    .line 14
    shl-long/2addr v0, p1

    .line 15
    const-wide v4, 0xffffffffL

    .line 20
    and-long/2addr v2, v4

    .line 21
    or-long/2addr v0, v2

    .line 22
    invoke-direct {p0, v0, v1}, Landroidx/compose/foundation/text/r8;->a(J)J

    .line 25
    move-result-wide v0

    .line 26
    invoke-virtual {p0, v0, v1}, Landroidx/compose/foundation/text/r8;->m(J)J

    .line 29
    move-result-wide v0

    .line 30
    and-long/2addr v0, v4

    .line 31
    long-to-int p1, v0

    .line 32
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 35
    move-result p1

    .line 36
    iget-object v0, p0, Landroidx/compose/foundation/text/r8;->a:Landroidx/compose/ui/text/m4;

    .line 38
    invoke-virtual {v0, p1}, Landroidx/compose/ui/text/m4;->s(F)I

    .line 41
    move-result p1

    .line 42
    return p1
.end method

.method public final g(JZ)I
    .locals 0

    .prologue
    .line 1
    if-eqz p3, :cond_0

    .line 3
    invoke-direct {p0, p1, p2}, Landroidx/compose/foundation/text/r8;->a(J)J

    .line 6
    move-result-wide p1

    .line 7
    :cond_0
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/text/r8;->m(J)J

    .line 10
    move-result-wide p1

    .line 11
    iget-object p3, p0, Landroidx/compose/foundation/text/r8;->a:Landroidx/compose/ui/text/m4;

    .line 13
    invoke-virtual {p3, p1, p2}, Landroidx/compose/ui/text/m4;->y(J)I

    .line 16
    move-result p1

    .line 17
    return p1
.end method

.method public final i()Landroidx/compose/ui/text/m4;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/r8;->a:Landroidx/compose/ui/text/m4;

    .line 3
    return-object v0
.end method

.method public final j(J)Z
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/compose/foundation/text/r8;->a(J)J

    .line 4
    move-result-wide p1

    .line 5
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/text/r8;->m(J)J

    .line 8
    move-result-wide p1

    .line 9
    iget-object v0, p0, Landroidx/compose/foundation/text/r8;->a:Landroidx/compose/ui/text/m4;

    .line 11
    const-wide v1, 0xffffffffL

    .line 16
    and-long/2addr v1, p1

    .line 17
    long-to-int v1, v1

    .line 18
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 21
    move-result v1

    .line 22
    invoke-virtual {v0, v1}, Landroidx/compose/ui/text/m4;->s(F)I

    .line 25
    move-result v0

    .line 26
    const/16 v1, 0x20

    .line 28
    shr-long/2addr p1, v1

    .line 29
    long-to-int p1, p1

    .line 30
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 33
    move-result p2

    .line 34
    iget-object v1, p0, Landroidx/compose/foundation/text/r8;->a:Landroidx/compose/ui/text/m4;

    .line 36
    invoke-virtual {v1, v0}, Landroidx/compose/ui/text/m4;->t(I)F

    .line 39
    move-result v1

    .line 40
    cmpl-float p2, p2, v1

    .line 42
    if-ltz p2, :cond_0

    .line 44
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 47
    move-result p1

    .line 48
    iget-object p2, p0, Landroidx/compose/foundation/text/r8;->a:Landroidx/compose/ui/text/m4;

    .line 50
    invoke-virtual {p2, v0}, Landroidx/compose/ui/text/m4;->u(I)F

    .line 53
    move-result p2

    .line 54
    cmpg-float p1, p1, p2

    .line 56
    if-gtz p1, :cond_0

    .line 58
    const/4 p1, 0x1

    .line 59
    return p1

    .line 60
    :cond_0
    const/4 p1, 0x0

    .line 61
    return p1
.end method

.method public final k(Landroidx/compose/ui/layout/j0;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/layout/j0;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/r8;->c:Landroidx/compose/ui/layout/j0;

    .line 3
    return-void
.end method

.method public final l(Landroidx/compose/ui/layout/j0;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/layout/j0;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/r8;->b:Landroidx/compose/ui/layout/j0;

    .line 3
    return-void
.end method

.method public final m(J)J
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/r8;->b:Landroidx/compose/ui/layout/j0;

    .line 3
    if-eqz v0, :cond_4

    .line 5
    invoke-interface {v0}, Landroidx/compose/ui/layout/j0;->z()Z

    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x0

    .line 10
    if-eqz v1, :cond_0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object v0, v2

    .line 14
    :goto_0
    if-nez v0, :cond_1

    .line 16
    goto :goto_1

    .line 17
    :cond_1
    iget-object v1, p0, Landroidx/compose/foundation/text/r8;->c:Landroidx/compose/ui/layout/j0;

    .line 19
    if-eqz v1, :cond_4

    .line 21
    invoke-interface {v1}, Landroidx/compose/ui/layout/j0;->z()Z

    .line 24
    move-result v3

    .line 25
    if-eqz v3, :cond_2

    .line 27
    move-object v2, v1

    .line 28
    :cond_2
    if-nez v2, :cond_3

    .line 30
    goto :goto_1

    .line 31
    :cond_3
    invoke-interface {v0, v2, p1, p2}, Landroidx/compose/ui/layout/j0;->w0(Landroidx/compose/ui/layout/j0;J)J

    .line 34
    move-result-wide p1

    .line 35
    :cond_4
    :goto_1
    return-wide p1
.end method

.method public final n(J)J
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/r8;->b:Landroidx/compose/ui/layout/j0;

    .line 3
    if-eqz v0, :cond_4

    .line 5
    invoke-interface {v0}, Landroidx/compose/ui/layout/j0;->z()Z

    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x0

    .line 10
    if-eqz v1, :cond_0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object v0, v2

    .line 14
    :goto_0
    if-nez v0, :cond_1

    .line 16
    goto :goto_1

    .line 17
    :cond_1
    iget-object v1, p0, Landroidx/compose/foundation/text/r8;->c:Landroidx/compose/ui/layout/j0;

    .line 19
    if-eqz v1, :cond_4

    .line 21
    invoke-interface {v1}, Landroidx/compose/ui/layout/j0;->z()Z

    .line 24
    move-result v3

    .line 25
    if-eqz v3, :cond_2

    .line 27
    move-object v2, v1

    .line 28
    :cond_2
    if-nez v2, :cond_3

    .line 30
    goto :goto_1

    .line 31
    :cond_3
    invoke-interface {v2, v0, p1, p2}, Landroidx/compose/ui/layout/j0;->w0(Landroidx/compose/ui/layout/j0;J)J

    .line 34
    move-result-wide p1

    .line 35
    :cond_4
    :goto_1
    return-wide p1
.end method
