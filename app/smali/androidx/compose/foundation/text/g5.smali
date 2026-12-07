.class public final Landroidx/compose/foundation/text/g5;
.super Ljava/lang/Object;
.source "KeyModifiers.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/foundation/text/g5$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0006\n\u0002\u0010\u0008\n\u0002\u0008\u0006\n\u0002\u0010\u000e\n\u0002\u0008\n\u0008\u0081@\u0018\u0000 \u00192\u00020\u0001:\u0001\u0017B1\u0008\u0016\u0012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u0002\u0012\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0002\u0012\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008B\u0011\u0008\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0018\u0010\u000e\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0000H\u0086\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010H\u00d6\u0001\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\tH\u00d6\u0001\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u001a\u0010\u0015\u001a\u00020\u00022\u0008\u0010\r\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003\u00a2\u0006\u0004\u0008\u0015\u0010\u0016R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0017\u0010\u0018\u0088\u0001\n\u0092\u0001\u00020\t\u00a8\u0006\u001a"
    }
    d2 = {
        "Landroidx/compose/foundation/text/g5;",
        "",
        "",
        "isAltPressed",
        "isCtrlPressed",
        "isMetaPressed",
        "isShiftPressed",
        "n",
        "(ZZZZ)I",
        "",
        "flags",
        "m",
        "(I)I",
        "other",
        "D",
        "(II)I",
        "",
        "toString",
        "()Ljava/lang/String;",
        "hashCode",
        "()I",
        "equals",
        "(Ljava/lang/Object;)Z",
        "a",
        "I",
        "b",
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

.annotation runtime Lkotlin/jvm/JvmInline;
.end annotation


# static fields
.field public static final b:Landroidx/compose/foundation/text/g5$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final c:I = 0x1

.field private static final d:I = 0x2

.field private static final e:I = 0x4

.field private static final f:I = 0x8

.field private static final g:I = 0x0

.field private static final h:I = 0x1

.field private static final i:I = 0x2

.field private static final j:I = 0x4

.field private static final k:I = 0x8

.field private static final l:I

.field private static final m:I

.field private static final n:I

.field private static final o:I

.field private static final p:I

.field private static final q:I


# instance fields
.field private final a:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/text/g5$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/foundation/text/g5;->b:Landroidx/compose/foundation/text/g5$a;

    .line 8
    const/4 v0, 0x1

    .line 9
    or-int/lit8 v0, v0, 0x8

    .line 11
    sput v0, Landroidx/compose/foundation/text/g5;->l:I

    .line 13
    const/4 v0, 0x2

    .line 14
    or-int/lit8 v0, v0, 0x8

    .line 16
    sput v0, Landroidx/compose/foundation/text/g5;->m:I

    .line 18
    const/4 v0, 0x4

    .line 19
    or-int/lit8 v0, v0, 0x8

    .line 21
    sput v0, Landroidx/compose/foundation/text/g5;->n:I

    .line 23
    const/4 v0, 0x2

    .line 24
    or-int/lit8 v0, v0, 0x1

    .line 26
    sput v0, Landroidx/compose/foundation/text/g5;->o:I

    .line 28
    const/4 v0, 0x2

    .line 29
    const/4 v1, 0x4

    .line 30
    or-int/2addr v0, v1

    .line 31
    sput v0, Landroidx/compose/foundation/text/g5;->p:I

    .line 33
    or-int/lit8 v0, v1, 0x8

    .line 35
    sput v0, Landroidx/compose/foundation/text/g5;->q:I

    .line 37
    return-void
.end method

.method private synthetic constructor <init>(I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/compose/foundation/text/g5;->a:I

    .line 6
    return-void
.end method

.method public static final A()I
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/text/g5;->b:Landroidx/compose/foundation/text/g5$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/foundation/text/g5;->j()I

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public static final B()I
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/text/g5;->b:Landroidx/compose/foundation/text/g5$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/foundation/text/g5;->k()I

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public static C(I)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Ljava/lang/Integer;->hashCode(I)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final D(II)I
    .locals 0

    .prologue
    .line 1
    or-int/2addr p0, p1

    .line 2
    return p0
.end method

.method public static E(I)Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    const-string v0, "KeyModifiers(flags="

    .line 3
    const/16 v1, 0x29

    .line 5
    invoke-static {v0, p0, v1}, Landroidx/compose/animation/core/z;->a(Ljava/lang/String;IC)Ljava/lang/String;

    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static final synthetic a()I
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/foundation/text/g5;->h:I

    .line 3
    return v0
.end method

.method public static final synthetic b()I
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/foundation/text/g5;->q:I

    .line 3
    return v0
.end method

.method public static final synthetic c()I
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/foundation/text/g5;->l:I

    .line 3
    return v0
.end method

.method public static final synthetic d()I
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/foundation/text/g5;->i:I

    .line 3
    return v0
.end method

.method public static final synthetic e()I
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/foundation/text/g5;->o:I

    .line 3
    return v0
.end method

.method public static final synthetic f()I
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/foundation/text/g5;->p:I

    .line 3
    return v0
.end method

.method public static final synthetic g()I
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/foundation/text/g5;->m:I

    .line 3
    return v0
.end method

.method public static final synthetic h()I
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/foundation/text/g5;->j:I

    .line 3
    return v0
.end method

.method public static final synthetic i()I
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/foundation/text/g5;->g:I

    .line 3
    return v0
.end method

.method public static final synthetic j()I
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/foundation/text/g5;->k:I

    .line 3
    return v0
.end method

.method public static final synthetic k()I
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/foundation/text/g5;->n:I

    .line 3
    return v0
.end method

.method public static final synthetic l(I)Landroidx/compose/foundation/text/g5;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/text/g5;

    .line 3
    invoke-direct {v0, p0}, Landroidx/compose/foundation/text/g5;-><init>(I)V

    .line 6
    return-object v0
.end method

.method private static m(I)I
    .locals 0

    .prologue
    .line 1
    return p0
.end method

.method public static n(ZZZZ)I
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 4
    const/4 p1, 0x2

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    move p1, v0

    .line 7
    :goto_0
    or-int/2addr p0, p1

    .line 8
    if-eqz p2, :cond_1

    .line 10
    const/4 p1, 0x4

    .line 11
    goto :goto_1

    .line 12
    :cond_1
    move p1, v0

    .line 13
    :goto_1
    or-int/2addr p0, p1

    .line 14
    if-eqz p3, :cond_2

    .line 16
    const/16 v0, 0x8

    .line 18
    :cond_2
    or-int/2addr p0, v0

    .line 19
    return p0
.end method

.method public static synthetic o(ZZZZILkotlin/jvm/internal/DefaultConstructorMarker;)I
    .locals 1

    .prologue
    .line 1
    and-int/lit8 p5, p4, 0x1

    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p5, :cond_0

    .line 6
    move p0, v0

    .line 7
    :cond_0
    and-int/lit8 p5, p4, 0x2

    .line 9
    if-eqz p5, :cond_1

    .line 11
    move p1, v0

    .line 12
    :cond_1
    and-int/lit8 p5, p4, 0x4

    .line 14
    if-eqz p5, :cond_2

    .line 16
    move p2, v0

    .line 17
    :cond_2
    and-int/lit8 p4, p4, 0x8

    .line 19
    if-eqz p4, :cond_3

    .line 21
    move p3, v0

    .line 22
    :cond_3
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/foundation/text/g5;->n(ZZZZ)I

    .line 25
    move-result p0

    .line 26
    return p0
.end method

.method public static p(ILjava/lang/Object;)Z
    .locals 2

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/compose/foundation/text/g5;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 6
    return v1

    .line 7
    :cond_0
    check-cast p1, Landroidx/compose/foundation/text/g5;

    .line 9
    iget p1, p1, Landroidx/compose/foundation/text/g5;->a:I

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

.method public static final q(II)Z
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

.method public static final r()I
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/text/g5;->b:Landroidx/compose/foundation/text/g5$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/foundation/text/g5;->a()I

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public static final s()I
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/text/g5;->b:Landroidx/compose/foundation/text/g5$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/foundation/text/g5;->b()I

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public static final t()I
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/text/g5;->b:Landroidx/compose/foundation/text/g5$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/foundation/text/g5;->c()I

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public static final u()I
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/text/g5;->b:Landroidx/compose/foundation/text/g5$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/foundation/text/g5;->d()I

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public static final v()I
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/text/g5;->b:Landroidx/compose/foundation/text/g5$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/foundation/text/g5;->e()I

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public static final w()I
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/text/g5;->b:Landroidx/compose/foundation/text/g5$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/foundation/text/g5;->f()I

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public static final x()I
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/text/g5;->b:Landroidx/compose/foundation/text/g5$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/foundation/text/g5;->g()I

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public static final y()I
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/text/g5;->b:Landroidx/compose/foundation/text/g5$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/foundation/text/g5;->h()I

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public static final z()I
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/text/g5;->b:Landroidx/compose/foundation/text/g5$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/foundation/text/g5;->i()I

    .line 9
    move-result v0

    .line 10
    return v0
.end method


# virtual methods
.method public final synthetic F()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/text/g5;->a:I

    .line 3
    return v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/text/g5;->a:I

    .line 3
    invoke-static {v0, p1}, Landroidx/compose/foundation/text/g5;->p(ILjava/lang/Object;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public hashCode()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/text/g5;->a:I

    .line 3
    invoke-static {v0}, Ljava/lang/Integer;->hashCode(I)I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/text/g5;->a:I

    .line 3
    invoke-static {v0}, Landroidx/compose/foundation/text/g5;->E(I)Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
