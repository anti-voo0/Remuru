.class public final Landroidx/constraintlayout/compose/w0;
.super Ljava/lang/Object;
.source "ConstraintLayoutBaseScope.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/constraintlayout/compose/w0$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0010\u0008\n\u0002\u0008\u0006\n\u0002\u0010\u000e\n\u0002\u0008\u000c\u0008\u0087@\u0018\u0000 \u00192\u00020\u0001:\u0001\u0014B\u001d\u0008\u0012\u0012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006B\u0011\u0008\u0002\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\t\u0010\nJ\u001b\u0010\u000c\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0000H\u0086\u0004\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0007H\u00d6\u0001\u00a2\u0006\u0004\u0008\u0011\u0010\nJ\u001a\u0010\u0012\u001a\u00020\u00022\u0008\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003\u00a2\u0006\u0004\u0008\u0012\u0010\u0013R\u0014\u0010\u0008\u001a\u00020\u00078\u0000X\u0080\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\u0015R\u0011\u0010\u0003\u001a\u00020\u00028F\u00a2\u0006\u0006\u001a\u0004\u0008\u0016\u0010\u0017R\u0014\u0010\u0004\u001a\u00020\u00028@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0018\u0010\u0017\u0088\u0001\u0008\u0092\u0001\u00020\u0007\u0082\u0002\u0007\n\u0005\u0008\u00a1\u001e0\u0001\u00a8\u0006\u001a"
    }
    d2 = {
        "Landroidx/constraintlayout/compose/w0;",
        "",
        "",
        "isPlaceLayoutsOnSpansFirst",
        "isSubGridByColRow",
        "f",
        "(ZZ)I",
        "",
        "value",
        "e",
        "(I)I",
        "other",
        "m",
        "(II)I",
        "",
        "n",
        "(I)Ljava/lang/String;",
        "j",
        "h",
        "(ILjava/lang/Object;)Z",
        "a",
        "I",
        "k",
        "(I)Z",
        "l",
        "b",
        "constraintlayout-compose_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation

.annotation runtime Lkotlin/jvm/JvmInline;
.end annotation


# static fields
.field public static final b:Landroidx/constraintlayout/compose/w0$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final c:I

.field private static final d:I

.field private static final e:I
    .annotation build Lqd/p;
    .end annotation
.end field


# instance fields
.field private final a:I


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .prologue
    .line 1
    new-instance v0, Landroidx/constraintlayout/compose/w0$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/constraintlayout/compose/w0;->b:Landroidx/constraintlayout/compose/w0$a;

    .line 8
    const/4 v0, 0x3

    .line 9
    const/4 v1, 0x0

    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-static {v1, v1, v0, v2}, Landroidx/constraintlayout/compose/w0;->g(ZZILkotlin/jvm/internal/DefaultConstructorMarker;)I

    .line 14
    move-result v0

    .line 15
    sput v0, Landroidx/constraintlayout/compose/w0;->c:I

    .line 17
    const/4 v0, 0x2

    .line 18
    const/4 v3, 0x1

    .line 19
    invoke-static {v3, v1, v0, v2}, Landroidx/constraintlayout/compose/w0;->g(ZZILkotlin/jvm/internal/DefaultConstructorMarker;)I

    .line 22
    move-result v0

    .line 23
    sput v0, Landroidx/constraintlayout/compose/w0;->d:I

    .line 25
    invoke-static {v1, v3, v3, v2}, Landroidx/constraintlayout/compose/w0;->g(ZZILkotlin/jvm/internal/DefaultConstructorMarker;)I

    .line 28
    move-result v0

    .line 29
    sput v0, Landroidx/constraintlayout/compose/w0;->e:I

    .line 31
    return-void
.end method

.method private synthetic constructor <init>(I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/constraintlayout/compose/w0;->a:I

    .line 6
    return-void
.end method

.method public static final synthetic a()I
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/constraintlayout/compose/w0;->c:I

    .line 3
    return v0
.end method

.method public static final synthetic b()I
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/constraintlayout/compose/w0;->d:I

    .line 3
    return v0
.end method

.method public static final synthetic c()I
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/constraintlayout/compose/w0;->e:I

    .line 3
    return v0
.end method

.method public static final synthetic d(I)Landroidx/constraintlayout/compose/w0;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/constraintlayout/compose/w0;

    .line 3
    invoke-direct {v0, p0}, Landroidx/constraintlayout/compose/w0;-><init>(I)V

    .line 6
    return-object v0
.end method

.method private static e(I)I
    .locals 0

    .prologue
    .line 1
    return p0
.end method

.method private static f(ZZ)I
    .locals 0

    .prologue
    .line 1
    if-eqz p0, :cond_0

    .line 3
    const/4 p0, 0x0

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    const/4 p0, 0x2

    .line 6
    :goto_0
    or-int/2addr p0, p1

    .line 7
    return p0
.end method

.method static synthetic g(ZZILkotlin/jvm/internal/DefaultConstructorMarker;)I
    .locals 1

    .prologue
    .line 1
    and-int/lit8 p3, p2, 0x1

    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p3, :cond_0

    .line 6
    move p0, v0

    .line 7
    :cond_0
    and-int/lit8 p2, p2, 0x2

    .line 9
    if-eqz p2, :cond_1

    .line 11
    move p1, v0

    .line 12
    :cond_1
    invoke-static {p0, p1}, Landroidx/constraintlayout/compose/w0;->f(ZZ)I

    .line 15
    move-result p0

    .line 16
    return p0
.end method

.method public static h(ILjava/lang/Object;)Z
    .locals 2

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/constraintlayout/compose/w0;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 6
    return v1

    .line 7
    :cond_0
    check-cast p1, Landroidx/constraintlayout/compose/w0;

    .line 9
    iget p1, p1, Landroidx/constraintlayout/compose/w0;->a:I

    .line 11
    if-eq p0, p1, :cond_1

    .line 13
    return v1

    .line 14
    :cond_1
    const/4 p0, 0x1

    .line 15
    return p0
.end method

.method public static final i(II)Z
    .locals 0

    .prologue
    .line 1
    if-ne p0, p1, :cond_0

    .line 3
    const/4 p0, 0x1

    .line 4
    return p0

    .line 5
    :cond_0
    const/4 p0, 0x0

    .line 6
    return p0
.end method

.method public static j(I)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Ljava/lang/Integer;->hashCode(I)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final k(I)Z
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p0, p0, 0x2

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

.method public static final l(I)Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    and-int/2addr p0, v0

    .line 3
    if-lez p0, :cond_0

    .line 5
    return v0

    .line 6
    :cond_0
    const/4 p0, 0x0

    .line 7
    return p0
.end method

.method public static final m(II)I
    .locals 2

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/constraintlayout/compose/w0;->k(I)Z

    .line 4
    move-result v0

    .line 5
    invoke-static {p1}, Landroidx/constraintlayout/compose/w0;->k(I)Z

    .line 8
    move-result v1

    .line 9
    or-int/2addr v0, v1

    .line 10
    invoke-static {p0}, Landroidx/constraintlayout/compose/w0;->l(I)Z

    .line 13
    move-result p0

    .line 14
    invoke-static {p1}, Landroidx/constraintlayout/compose/w0;->l(I)Z

    .line 17
    move-result p1

    .line 18
    or-int/2addr p0, p1

    .line 19
    invoke-static {v0, p0}, Landroidx/constraintlayout/compose/w0;->f(ZZ)I

    .line 22
    move-result p0

    .line 23
    return p0
.end method

.method public static n(I)Ljava/lang/String;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "GridFlag(isPlaceLayoutsOnSpansFirst = "

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    invoke-static {p0}, Landroidx/constraintlayout/compose/w0;->k(I)Z

    .line 11
    move-result p0

    .line 12
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 15
    const/16 p0, 0x29

    .line 17
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 20
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/compose/w0;->a:I

    .line 3
    invoke-static {v0, p1}, Landroidx/constraintlayout/compose/w0;->h(ILjava/lang/Object;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public hashCode()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/compose/w0;->a:I

    .line 3
    invoke-static {v0}, Ljava/lang/Integer;->hashCode(I)I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final synthetic o()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/compose/w0;->a:I

    .line 3
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/compose/w0;->a:I

    .line 3
    invoke-static {v0}, Landroidx/constraintlayout/compose/w0;->n(I)Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
