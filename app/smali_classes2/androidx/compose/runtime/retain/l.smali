.class final Landroidx/compose/runtime/retain/l;
.super Ljava/lang/Object;
.source "Retain.kt"


# annotations
.annotation build Landroidx/compose/runtime/a9;
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0002\u0008\u000c\u0008\u0003\u0018\u00002\u00020\u0001B/\u0012\u0012\u0010\u0003\u001a\u000e\u0012\u0008\u0008\u0001\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0002\u0012\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\t\u0010\nJ\u001a\u0010\r\u001a\u00020\u000c2\u0008\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010R \u0010\u0003\u001a\u000e\u0012\u0008\u0008\u0001\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\u0012R\u001b\u0010\u0006\u001a\u00060\u0004j\u0002`\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0013\u0010\u0014\u001a\u0004\u0008\u0011\u0010\u0015R\u0017\u0010\u0008\u001a\u00020\u00078\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0016\u0010\u0017\u001a\u0004\u0008\u0013\u0010\u0010\u00a8\u0006\u0018"
    }
    d2 = {
        "Landroidx/compose/runtime/retain/l;",
        "",
        "",
        "keys",
        "",
        "Landroidx/compose/runtime/CompositeKeyHashCode;",
        "positionalKey",
        "",
        "typeHash",
        "<init>",
        "([Ljava/lang/Object;JI)V",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "hashCode",
        "()I",
        "a",
        "[Ljava/lang/Object;",
        "b",
        "J",
        "()J",
        "c",
        "I",
        "runtime-retain"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final a:[Ljava/lang/Object;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final b:J

.field private final c:I


# direct methods
.method public constructor <init>([Ljava/lang/Object;JI)V
    .locals 0
    .param p1    # [Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/runtime/retain/l;->a:[Ljava/lang/Object;

    .line 6
    iput-wide p2, p0, Landroidx/compose/runtime/retain/l;->b:J

    .line 8
    iput p4, p0, Landroidx/compose/runtime/retain/l;->c:I

    .line 10
    return-void
.end method


# virtual methods
.method public final a()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/runtime/retain/l;->b:J

    .line 3
    return-wide v0
.end method

.method public final b()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/retain/l;->c:I

    .line 3
    return v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/compose/runtime/retain/l;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p1, Landroidx/compose/runtime/retain/l;

    .line 7
    iget-wide v0, p1, Landroidx/compose/runtime/retain/l;->b:J

    .line 9
    iget-wide v2, p0, Landroidx/compose/runtime/retain/l;->b:J

    .line 11
    cmp-long v0, v0, v2

    .line 13
    if-nez v0, :cond_0

    .line 15
    iget v0, p1, Landroidx/compose/runtime/retain/l;->c:I

    .line 17
    iget v1, p0, Landroidx/compose/runtime/retain/l;->c:I

    .line 19
    if-ne v0, v1, :cond_0

    .line 21
    iget-object p1, p1, Landroidx/compose/runtime/retain/l;->a:[Ljava/lang/Object;

    .line 23
    iget-object v0, p0, Landroidx/compose/runtime/retain/l;->a:[Ljava/lang/Object;

    .line 25
    invoke-static {p1, v0}, Ljava/util/Arrays;->equals([Ljava/lang/Object;[Ljava/lang/Object;)Z

    .line 28
    move-result p1

    .line 29
    if-eqz p1, :cond_0

    .line 31
    const/4 p1, 0x1

    .line 32
    return p1

    .line 33
    :cond_0
    const/4 p1, 0x0

    .line 34
    return p1
.end method

.method public hashCode()I
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/retain/l;->a:[Ljava/lang/Object;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-static {v0}, Ljava/util/Arrays;->hashCode([Ljava/lang/Object;)I

    .line 8
    move-result v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    const/16 v1, 0x1f

    .line 13
    mul-int/2addr v0, v1

    .line 14
    iget-wide v2, p0, Landroidx/compose/runtime/retain/l;->b:J

    .line 16
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/foundation/h4;->a(JII)I

    .line 19
    move-result v0

    .line 20
    iget v1, p0, Landroidx/compose/runtime/retain/l;->c:I

    .line 22
    invoke-static {v1}, Ljava/lang/Integer;->hashCode(I)I

    .line 25
    move-result v1

    .line 26
    add-int/2addr v1, v0

    .line 27
    return v1
.end method
