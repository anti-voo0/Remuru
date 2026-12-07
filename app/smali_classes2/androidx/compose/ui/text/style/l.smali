.class public final Landroidx/compose/ui/text/style/l;
.super Ljava/lang/Object;
.source "TextAlign.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/text/style/l$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0005\n\u0002\u0010\u000b\n\u0002\u0008\u0007\u0008\u0087@\u0018\u0000 \u00122\u00020\u0001:\u0001\u000fB\u0011\u0008\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0010\u0010\t\u001a\u00020\u0002H\u00d6\u0001\u00a2\u0006\u0004\u0008\t\u0010\nJ\u001a\u0010\r\u001a\u00020\u000c2\u0008\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003\u00a2\u0006\u0004\u0008\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000f\u0010\u0010\u001a\u0004\u0008\u0011\u0010\n\u0088\u0001\u0003\u0092\u0001\u00020\u0002\u00a8\u0006\u0013"
    }
    d2 = {
        "Landroidx/compose/ui/text/style/l;",
        "",
        "",
        "value",
        "i",
        "(I)I",
        "",
        "n",
        "(I)Ljava/lang/String;",
        "hashCode",
        "()I",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "a",
        "I",
        "l",
        "b",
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

.annotation runtime Lkotlin/jvm/JvmInline;
.end annotation


# static fields
.field public static final b:Landroidx/compose/ui/text/style/l$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final c:I = 0x1

.field private static final d:I = 0x2

.field private static final e:I = 0x3

.field private static final f:I = 0x4

.field private static final g:I = 0x5

.field private static final h:I = 0x6

.field private static final i:I


# instance fields
.field private final a:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/text/style/l$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/ui/text/style/l;->b:Landroidx/compose/ui/text/style/l$a;

    .line 8
    return-void
.end method

.method private synthetic constructor <init>(I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/compose/ui/text/style/l;->a:I

    .line 6
    return-void
.end method

.method public static final synthetic a()I
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/ui/text/style/l;->e:I

    .line 3
    return v0
.end method

.method public static final synthetic b()I
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/ui/text/style/l;->h:I

    .line 3
    return v0
.end method

.method public static final synthetic c()I
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/ui/text/style/l;->f:I

    .line 3
    return v0
.end method

.method public static final synthetic d()I
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/ui/text/style/l;->c:I

    .line 3
    return v0
.end method

.method public static final synthetic e()I
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/ui/text/style/l;->d:I

    .line 3
    return v0
.end method

.method public static final synthetic f()I
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/ui/text/style/l;->g:I

    .line 3
    return v0
.end method

.method public static final synthetic g()I
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/ui/text/style/l;->i:I

    .line 3
    return v0
.end method

.method public static final synthetic h(I)Landroidx/compose/ui/text/style/l;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/text/style/l;

    .line 3
    invoke-direct {v0, p0}, Landroidx/compose/ui/text/style/l;-><init>(I)V

    .line 6
    return-object v0
.end method

.method public static i(I)I
    .locals 0

    .prologue
    .line 1
    return p0
.end method

.method public static j(ILjava/lang/Object;)Z
    .locals 2

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/compose/ui/text/style/l;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 6
    return v1

    .line 7
    :cond_0
    check-cast p1, Landroidx/compose/ui/text/style/l;

    .line 9
    iget p1, p1, Landroidx/compose/ui/text/style/l;->a:I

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

.method public static final k(II)Z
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

.method public static m(I)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Ljava/lang/Integer;->hashCode(I)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static n(I)Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget v0, Landroidx/compose/ui/text/style/l;->c:I

    .line 3
    if-ne p0, v0, :cond_0

    .line 5
    const-string p0, "Left"

    .line 7
    return-object p0

    .line 8
    :cond_0
    sget v0, Landroidx/compose/ui/text/style/l;->d:I

    .line 10
    if-ne p0, v0, :cond_1

    .line 12
    const-string p0, "Right"

    .line 14
    return-object p0

    .line 15
    :cond_1
    sget v0, Landroidx/compose/ui/text/style/l;->e:I

    .line 17
    if-ne p0, v0, :cond_2

    .line 19
    const-string p0, "Center"

    .line 21
    return-object p0

    .line 22
    :cond_2
    sget v0, Landroidx/compose/ui/text/style/l;->f:I

    .line 24
    if-ne p0, v0, :cond_3

    .line 26
    const-string p0, "Justify"

    .line 28
    return-object p0

    .line 29
    :cond_3
    sget v0, Landroidx/compose/ui/text/style/l;->g:I

    .line 31
    if-ne p0, v0, :cond_4

    .line 33
    const-string p0, "Start"

    .line 35
    return-object p0

    .line 36
    :cond_4
    sget v0, Landroidx/compose/ui/text/style/l;->h:I

    .line 38
    if-ne p0, v0, :cond_5

    .line 40
    const-string p0, "End"

    .line 42
    return-object p0

    .line 43
    :cond_5
    sget v0, Landroidx/compose/ui/text/style/l;->i:I

    .line 45
    if-ne p0, v0, :cond_6

    .line 47
    const-string p0, "Unspecified"

    .line 49
    return-object p0

    .line 50
    :cond_6
    const-string p0, "Invalid"

    .line 52
    return-object p0
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/text/style/l;->a:I

    .line 3
    invoke-static {v0, p1}, Landroidx/compose/ui/text/style/l;->j(ILjava/lang/Object;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public hashCode()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/text/style/l;->a:I

    .line 3
    invoke-static {v0}, Ljava/lang/Integer;->hashCode(I)I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final l()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/text/style/l;->a:I

    .line 3
    return v0
.end method

.method public final synthetic o()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/text/style/l;->a:I

    .line 3
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/text/style/l;->a:I

    .line 3
    invoke-static {v0}, Landroidx/compose/ui/text/style/l;->n(I)Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
