.class public final Landroidx/compose/ui/node/p2;
.super Ljava/lang/Object;
.source "TouchBoundsExpansion.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/node/p2$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0005\n\u0002\u0010\u000b\n\u0002\u0008\u0012\u0008\u0087@\u0018\u0000 #2\u00020\u0001:\u0001\u0015B\u0011\u0008\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0000\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0000\u00a2\u0006\u0004\u0008\u000b\u0010\nJ\u0010\u0010\r\u001a\u00020\u000cH\u00d6\u0001\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0008H\u00d6\u0001\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003\u00a2\u0006\u0004\u0008\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010\u0016R\u0011\u0010\u0019\u001a\u00020\u00088F\u00a2\u0006\u0006\u001a\u0004\u0008\u0017\u0010\u0018R\u0011\u0010\u001b\u001a\u00020\u00088F\u00a2\u0006\u0006\u001a\u0004\u0008\u001a\u0010\u0018R\u0011\u0010\u001d\u001a\u00020\u00088F\u00a2\u0006\u0006\u001a\u0004\u0008\u001c\u0010\u0018R\u0011\u0010\u001f\u001a\u00020\u00088F\u00a2\u0006\u0006\u001a\u0004\u0008\u001e\u0010\u0018R\u0011\u0010\"\u001a\u00020\u00128F\u00a2\u0006\u0006\u001a\u0004\u0008 \u0010!\u0088\u0001\u0003\u0092\u0001\u00020\u0002\u00a8\u0006$"
    }
    d2 = {
        "Landroidx/compose/ui/node/p2;",
        "",
        "",
        "packedValue",
        "e",
        "(J)J",
        "Landroidx/compose/ui/unit/x;",
        "layoutDirection",
        "",
        "c",
        "(JLandroidx/compose/ui/unit/x;)I",
        "d",
        "",
        "toString",
        "()Ljava/lang/String;",
        "hashCode",
        "()I",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "a",
        "J",
        "j",
        "(J)I",
        "start",
        "k",
        "top",
        "i",
        "end",
        "h",
        "bottom",
        "m",
        "(J)Z",
        "isLayoutDirectionAware",
        "b",
        "ui"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation runtime Lkotlin/jvm/JvmInline;
.end annotation


# static fields
.field public static final b:Landroidx/compose/ui/node/p2$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final c:J

.field private static final d:I = 0x7fff

.field private static final e:I = 0xf

.field public static final f:I = 0x7fff

.field private static final g:J = -0x8000000000000000L


# instance fields
.field private final a:J


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/node/p2$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/ui/node/p2;->b:Landroidx/compose/ui/node/p2$a;

    .line 8
    const/16 v5, 0xe

    .line 10
    const/4 v6, 0x0

    .line 11
    const/4 v1, 0x0

    .line 12
    const/4 v2, 0x0

    .line 13
    const/4 v3, 0x0

    .line 14
    const/4 v4, 0x0

    .line 15
    invoke-static/range {v1 .. v6}, Landroidx/compose/ui/node/q2;->d(IIIIILjava/lang/Object;)J

    .line 18
    move-result-wide v0

    .line 19
    sput-wide v0, Landroidx/compose/ui/node/p2;->c:J

    .line 21
    return-void
.end method

.method private synthetic constructor <init>(J)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-wide p1, p0, Landroidx/compose/ui/node/p2;->a:J

    .line 6
    return-void
.end method

.method public static final synthetic a()J
    .locals 2

    .prologue
    .line 1
    sget-wide v0, Landroidx/compose/ui/node/p2;->c:J

    .line 3
    return-wide v0
.end method

.method public static final synthetic b(J)Landroidx/compose/ui/node/p2;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/node/p2;

    .line 3
    invoke-direct {v0, p0, p1}, Landroidx/compose/ui/node/p2;-><init>(J)V

    .line 6
    return-object v0
.end method

.method public static final c(JLandroidx/compose/ui/unit/x;)I
    .locals 1
    .param p2    # Landroidx/compose/ui/unit/x;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/ui/node/p2;->m(J)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 7
    sget-object v0, Landroidx/compose/ui/unit/x;->Ltr:Landroidx/compose/ui/unit/x;

    .line 9
    if-ne p2, v0, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-static {p0, p1}, Landroidx/compose/ui/node/p2;->i(J)I

    .line 15
    move-result p0

    .line 16
    return p0

    .line 17
    :cond_1
    :goto_0
    invoke-static {p0, p1}, Landroidx/compose/ui/node/p2;->j(J)I

    .line 20
    move-result p0

    .line 21
    return p0
.end method

.method public static final d(JLandroidx/compose/ui/unit/x;)I
    .locals 1
    .param p2    # Landroidx/compose/ui/unit/x;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/ui/node/p2;->m(J)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 7
    sget-object v0, Landroidx/compose/ui/unit/x;->Ltr:Landroidx/compose/ui/unit/x;

    .line 9
    if-ne p2, v0, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-static {p0, p1}, Landroidx/compose/ui/node/p2;->j(J)I

    .line 15
    move-result p0

    .line 16
    return p0

    .line 17
    :cond_1
    :goto_0
    invoke-static {p0, p1}, Landroidx/compose/ui/node/p2;->i(J)I

    .line 20
    move-result p0

    .line 21
    return p0
.end method

.method public static e(J)J
    .locals 0

    .prologue
    .line 1
    return-wide p0
.end method

.method public static f(JLjava/lang/Object;)Z
    .locals 4

    .prologue
    .line 1
    instance-of v0, p2, Landroidx/compose/ui/node/p2;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 6
    return v1

    .line 7
    :cond_0
    check-cast p2, Landroidx/compose/ui/node/p2;

    .line 9
    iget-wide v2, p2, Landroidx/compose/ui/node/p2;->a:J

    .line 11
    cmp-long p0, p0, v2

    .line 13
    if-eqz p0, :cond_1

    .line 15
    return v1

    .line 16
    :cond_1
    const/4 p0, 0x1

    .line 17
    return p0
.end method

.method public static final g(JJ)Z
    .locals 0

    .prologue
    .line 1
    cmp-long p0, p0, p2

    .line 3
    if-nez p0, :cond_0

    .line 5
    const/4 p0, 0x1

    .line 6
    return p0

    .line 7
    :cond_0
    const/4 p0, 0x0

    .line 8
    return p0
.end method

.method public static final h(J)I
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/node/p2;->b:Landroidx/compose/ui/node/p2$a;

    .line 3
    const/4 v1, 0x3

    .line 4
    invoke-static {v0, p0, p1, v1}, Landroidx/compose/ui/node/p2$a;->c(Landroidx/compose/ui/node/p2$a;JI)I

    .line 7
    move-result p0

    .line 8
    return p0
.end method

.method public static final i(J)I
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/node/p2;->b:Landroidx/compose/ui/node/p2$a;

    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-static {v0, p0, p1, v1}, Landroidx/compose/ui/node/p2$a;->c(Landroidx/compose/ui/node/p2$a;JI)I

    .line 7
    move-result p0

    .line 8
    return p0
.end method

.method public static final j(J)I
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/node/p2;->b:Landroidx/compose/ui/node/p2$a;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, p0, p1, v1}, Landroidx/compose/ui/node/p2$a;->c(Landroidx/compose/ui/node/p2$a;JI)I

    .line 7
    move-result p0

    .line 8
    return p0
.end method

.method public static final k(J)I
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/node/p2;->b:Landroidx/compose/ui/node/p2$a;

    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, p0, p1, v1}, Landroidx/compose/ui/node/p2$a;->c(Landroidx/compose/ui/node/p2$a;JI)I

    .line 7
    move-result p0

    .line 8
    return p0
.end method

.method public static l(J)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Ljava/lang/Long;->hashCode(J)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final m(J)Z
    .locals 2

    .prologue
    .line 1
    const-wide/high16 v0, -0x8000000000000000L

    .line 3
    and-long/2addr p0, v0

    .line 4
    const-wide/16 v0, 0x0

    .line 6
    cmp-long p0, p0, v0

    .line 8
    if-eqz p0, :cond_0

    .line 10
    const/4 p0, 0x1

    .line 11
    return p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return p0
.end method

.method public static n(J)Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "TouchBoundsExpansion(packedValue="

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    invoke-virtual {v0, p0, p1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 11
    const/16 p0, 0x29

    .line 13
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 16
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/node/p2;->a:J

    .line 3
    invoke-static {v0, v1, p1}, Landroidx/compose/ui/node/p2;->f(JLjava/lang/Object;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public hashCode()I
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/node/p2;->a:J

    .line 3
    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final synthetic o()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/node/p2;->a:J

    .line 3
    return-wide v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/node/p2;->a:J

    .line 3
    invoke-static {v0, v1}, Landroidx/compose/ui/node/p2;->n(J)Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
