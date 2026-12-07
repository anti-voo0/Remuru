.class final Landroidx/compose/foundation/text/input/a;
.super Ljava/lang/Object;
.source "InputTransformation.kt"

# interfaces
.implements Landroidx/compose/foundation/text/input/c;


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nInputTransformation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InputTransformation.kt\nandroidx/compose/foundation/text/input/AllCapsTransformation\n+ 2 TextFieldBuffer.kt\nandroidx/compose/foundation/text/input/TextFieldBufferKt\n*L\n1#1,250:1\n678#2,7:251\n*S KotlinDebug\n*F\n+ 1 InputTransformation.kt\nandroidx/compose/foundation/text/input/AllCapsTransformation\n*L\n219#1:251,7\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0004\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0082\u0008\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002H\u00c2\u0003\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0013\u0010\n\u001a\u00020\t*\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u001a\u0010\u000f\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002H\u00c6\u0001\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011H\u00d6\u0001\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\u0008\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u00d6\u0003\u00a2\u0006\u0004\u0008\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\u0019R\u001a\u0010\u001f\u001a\u00020\u001a8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u001b\u0010\u001c\u001a\u0004\u0008\u001d\u0010\u001e\u00a8\u0006 "
    }
    d2 = {
        "Landroidx/compose/foundation/text/input/a;",
        "Landroidx/compose/foundation/text/input/c;",
        "La1/d;",
        "locale",
        "<init>",
        "(La1/d;)V",
        "a",
        "()La1/d;",
        "Landroidx/compose/foundation/text/input/k;",
        "",
        "x0",
        "(Landroidx/compose/foundation/text/input/k;)V",
        "",
        "toString",
        "()Ljava/lang/String;",
        "b",
        "(La1/d;)Landroidx/compose/foundation/text/input/a;",
        "",
        "hashCode",
        "()I",
        "",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "La1/d;",
        "Landroidx/compose/foundation/text/m5;",
        "c",
        "Landroidx/compose/foundation/text/m5;",
        "y0",
        "()Landroidx/compose/foundation/text/m5;",
        "keyboardOptions",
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
        "SMAP\nInputTransformation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InputTransformation.kt\nandroidx/compose/foundation/text/input/AllCapsTransformation\n+ 2 TextFieldBuffer.kt\nandroidx/compose/foundation/text/input/TextFieldBufferKt\n*L\n1#1,250:1\n678#2,7:251\n*S KotlinDebug\n*F\n+ 1 InputTransformation.kt\nandroidx/compose/foundation/text/input/AllCapsTransformation\n*L\n219#1:251,7\n*E\n"
    }
.end annotation


# instance fields
.field private final b:La1/d;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Landroidx/compose/foundation/text/m5;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(La1/d;)V
    .locals 10
    .param p1    # La1/d;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/input/a;->b:La1/d;

    .line 6
    new-instance v0, Landroidx/compose/foundation/text/m5;

    .line 8
    sget-object p1, Landroidx/compose/ui/text/input/a0;->b:Landroidx/compose/ui/text/input/a0$a;

    .line 10
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    invoke-static {}, Landroidx/compose/ui/text/input/a0;->a()I

    .line 16
    move-result v1

    .line 17
    const/16 v8, 0x7e

    .line 19
    const/4 v9, 0x0

    .line 20
    const/4 v2, 0x0

    .line 21
    const/4 v3, 0x0

    .line 22
    const/4 v4, 0x0

    .line 23
    const/4 v5, 0x0

    .line 24
    const/4 v6, 0x0

    .line 25
    const/4 v7, 0x0

    .line 26
    invoke-direct/range {v0 .. v9}, Landroidx/compose/foundation/text/m5;-><init>(ILjava/lang/Boolean;IILandroidx/compose/ui/text/input/p0;Ljava/lang/Boolean;La1/e;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 29
    iput-object v0, p0, Landroidx/compose/foundation/text/input/a;->c:Landroidx/compose/foundation/text/m5;

    .line 31
    return-void
.end method

.method private final a()La1/d;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/a;->b:La1/d;

    .line 3
    return-object v0
.end method

.method public static c(Landroidx/compose/foundation/text/input/a;La1/d;ILjava/lang/Object;)Landroidx/compose/foundation/text/input/a;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 3
    if-eqz p2, :cond_0

    .line 5
    iget-object p1, p0, Landroidx/compose/foundation/text/input/a;->b:La1/d;

    .line 7
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    new-instance p0, Landroidx/compose/foundation/text/input/a;

    .line 12
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/input/a;-><init>(La1/d;)V

    .line 15
    return-object p0
.end method


# virtual methods
.method public final b(La1/d;)Landroidx/compose/foundation/text/input/a;
    .locals 1
    .param p1    # La1/d;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/text/input/a;

    .line 3
    invoke-direct {v0, p1}, Landroidx/compose/foundation/text/input/a;-><init>(La1/d;)V

    .line 6
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 3
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Landroidx/compose/foundation/text/input/a;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Landroidx/compose/foundation/text/input/a;

    .line 13
    iget-object v1, p0, Landroidx/compose/foundation/text/input/a;->b:La1/d;

    .line 15
    iget-object p1, p1, Landroidx/compose/foundation/text/input/a;->b:La1/d;

    .line 17
    invoke-static {v1, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 20
    move-result p1

    .line 21
    if-nez p1, :cond_2

    .line 23
    return v2

    .line 24
    :cond_2
    return v0
.end method

.method public hashCode()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/a;->b:La1/d;

    .line 3
    invoke-virtual {v0}, La1/d;->hashCode()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "InputTransformation.allCaps(locale="

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Landroidx/compose/foundation/text/input/a;->b:La1/d;

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 13
    const/16 v1, 0x29

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    move-result-object v0

    .line 22
    return-object v0
.end method

.method public x0(Landroidx/compose/foundation/text/input/k;)V
    .locals 11
    .param p1    # Landroidx/compose/foundation/text/input/k;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/k;->l()Landroidx/compose/foundation/text/input/internal/p;

    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/p;->a()I

    .line 9
    move-result v2

    .line 10
    if-ge v1, v2, :cond_1

    .line 12
    invoke-virtual {v0, v1}, Landroidx/compose/foundation/text/input/internal/p;->c(I)J

    .line 15
    move-result-wide v2

    .line 16
    invoke-virtual {v0, v1}, Landroidx/compose/foundation/text/input/internal/p;->b(I)J

    .line 19
    invoke-static {v2, v3}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 22
    move-result v4

    .line 23
    if-nez v4, :cond_0

    .line 25
    invoke-static {v2, v3}, Landroidx/compose/ui/text/t4;->l(J)I

    .line 28
    move-result v6

    .line 29
    invoke-static {v2, v3}, Landroidx/compose/ui/text/t4;->k(J)I

    .line 32
    move-result v7

    .line 33
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/k;->e()Ljava/lang/CharSequence;

    .line 36
    move-result-object v4

    .line 37
    invoke-static {v4, v2, v3}, Landroidx/compose/ui/text/u4;->e(Ljava/lang/CharSequence;J)Ljava/lang/String;

    .line 40
    move-result-object v2

    .line 41
    iget-object v3, p0, Landroidx/compose/foundation/text/input/a;->b:La1/d;

    .line 43
    invoke-static {v2, v3}, Landroidx/compose/ui/text/e4;->g(Ljava/lang/String;La1/d;)Ljava/lang/String;

    .line 46
    move-result-object v8

    .line 47
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 50
    move-result v10

    .line 51
    const/4 v9, 0x0

    .line 52
    move-object v5, p1

    .line 53
    invoke-virtual/range {v5 .. v10}, Landroidx/compose/foundation/text/input/k;->D(IILjava/lang/CharSequence;II)V

    .line 56
    goto :goto_1

    .line 57
    :cond_0
    move-object v5, p1

    .line 58
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 60
    move-object p1, v5

    .line 61
    goto :goto_0

    .line 62
    :cond_1
    return-void
.end method

.method public y0()Landroidx/compose/foundation/text/m5;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/a;->c:Landroidx/compose/foundation/text/m5;

    .line 3
    return-object v0
.end method
