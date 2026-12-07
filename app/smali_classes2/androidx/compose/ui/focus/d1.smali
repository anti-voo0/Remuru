.class public final Landroidx/compose/ui/focus/d1;
.super Ljava/lang/Object;
.source "Focusability.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/focus/d1$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nFocusability.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Focusability.kt\nandroidx/compose/ui/focus/Focusability\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,74:1\n1#2:75\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u000b\u0008\u0087@\u0018\u0000 \u00152\u00020\u0001:\u0001\u0013B\u0011\u0008\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0017\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0000\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002H\u00d6\u0001\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u000b2\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003\u00a2\u0006\u0004\u0008\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u0014\u0088\u0001\u0003\u0092\u0001\u00020\u0002\u00a8\u0006\u0016"
    }
    d2 = {
        "Landroidx/compose/ui/focus/d1;",
        "",
        "",
        "value",
        "f",
        "(I)I",
        "",
        "j",
        "(I)Ljava/lang/String;",
        "Landroidx/compose/ui/node/h;",
        "node",
        "",
        "e",
        "(ILandroidx/compose/ui/node/h;)Z",
        "hashCode",
        "()I",
        "other",
        "equals",
        "(Ljava/lang/Object;)Z",
        "a",
        "I",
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

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nFocusability.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Focusability.kt\nandroidx/compose/ui/focus/Focusability\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,74:1\n1#2:75\n*E\n"
    }
.end annotation


# static fields
.field public static final b:Landroidx/compose/ui/focus/d1$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final c:I = 0x1

.field private static final d:I = 0x0

.field private static final e:I = 0x2


# instance fields
.field private final a:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/focus/d1$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/ui/focus/d1;->b:Landroidx/compose/ui/focus/d1$a;

    .line 8
    return-void
.end method

.method private synthetic constructor <init>(I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/compose/ui/focus/d1;->a:I

    .line 6
    return-void
.end method

.method public static final synthetic a()I
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/ui/focus/d1;->c:I

    .line 3
    return v0
.end method

.method public static final synthetic b()I
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/ui/focus/d1;->e:I

    .line 3
    return v0
.end method

.method public static final synthetic c()I
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/ui/focus/d1;->d:I

    .line 3
    return v0
.end method

.method public static final synthetic d(I)Landroidx/compose/ui/focus/d1;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/focus/d1;

    .line 3
    invoke-direct {v0, p0}, Landroidx/compose/ui/focus/d1;-><init>(I)V

    .line 6
    return-object v0
.end method

.method public static final e(ILandroidx/compose/ui/node/h;)Z
    .locals 3
    .param p1    # Landroidx/compose/ui/node/h;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    sget v0, Landroidx/compose/ui/focus/d1;->c:I

    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne p0, v0, :cond_0

    .line 6
    return v1

    .line 7
    :cond_0
    sget v0, Landroidx/compose/ui/focus/d1;->d:I

    .line 9
    const/4 v2, 0x0

    .line 10
    if-ne p0, v0, :cond_2

    .line 12
    invoke-static {}, Landroidx/compose/ui/platform/o1;->t()Landroidx/compose/runtime/g6;

    .line 15
    move-result-object p0

    .line 16
    invoke-static {p1, p0}, Landroidx/compose/ui/node/i;->a(Landroidx/compose/ui/node/h;Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 19
    move-result-object p0

    .line 20
    check-cast p0, Lr0/c;

    .line 22
    invoke-interface {p0}, Lr0/c;->b()I

    .line 25
    move-result p0

    .line 26
    sget-object p1, Lr0/a;->b:Lr0/a$a;

    .line 28
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    invoke-static {}, Lr0/a;->b()I

    .line 34
    move-result p1

    .line 35
    if-ne p0, p1, :cond_1

    .line 37
    move v2, v1

    .line 38
    :cond_1
    xor-int/lit8 p0, v2, 0x1

    .line 40
    return p0

    .line 41
    :cond_2
    sget p1, Landroidx/compose/ui/focus/d1;->e:I

    .line 43
    if-ne p0, p1, :cond_3

    .line 45
    return v2

    .line 46
    :cond_3
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 48
    const-string p1, "Unknown Focusability"

    .line 50
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    throw p0
.end method

.method private static f(I)I
    .locals 0

    .prologue
    .line 1
    return p0
.end method

.method public static g(ILjava/lang/Object;)Z
    .locals 2

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/compose/ui/focus/d1;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 6
    return v1

    .line 7
    :cond_0
    check-cast p1, Landroidx/compose/ui/focus/d1;

    .line 9
    iget p1, p1, Landroidx/compose/ui/focus/d1;->a:I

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

.method public static final h(II)Z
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

.method public static i(I)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Ljava/lang/Integer;->hashCode(I)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static j(I)Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget v0, Landroidx/compose/ui/focus/d1;->c:I

    .line 3
    if-ne p0, v0, :cond_0

    .line 5
    const-string p0, "Always"

    .line 7
    return-object p0

    .line 8
    :cond_0
    sget v0, Landroidx/compose/ui/focus/d1;->d:I

    .line 10
    if-ne p0, v0, :cond_1

    .line 12
    const-string p0, "SystemDefined"

    .line 14
    return-object p0

    .line 15
    :cond_1
    sget v0, Landroidx/compose/ui/focus/d1;->e:I

    .line 17
    if-ne p0, v0, :cond_2

    .line 19
    const-string p0, "Never"

    .line 21
    return-object p0

    .line 22
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 24
    const-string v0, "Unknown Focusability"

    .line 26
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 29
    throw p0
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/focus/d1;->a:I

    .line 3
    invoke-static {v0, p1}, Landroidx/compose/ui/focus/d1;->g(ILjava/lang/Object;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public hashCode()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/focus/d1;->a:I

    .line 3
    invoke-static {v0}, Ljava/lang/Integer;->hashCode(I)I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final synthetic k()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/focus/d1;->a:I

    .line 3
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/focus/d1;->a:I

    .line 3
    invoke-static {v0}, Landroidx/compose/ui/focus/d1;->j(I)Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
