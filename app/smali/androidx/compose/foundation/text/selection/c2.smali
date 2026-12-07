.class public final Landroidx/compose/foundation/text/selection/c2;
.super Ljava/lang/Object;
.source "SelectionHandles.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\r\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u000e\u0008\u0081\u0008\u0018\u00002\u00020\u0001B\'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0010\u0010\u000c\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004H\u00c6\u0003\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0006H\u00c6\u0003\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0008H\u00c6\u0003\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J8\u0010\u0014\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\t\u001a\u00020\u0008H\u00c6\u0001\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016H\u00d6\u0001\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019H\u00d6\u0001\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u001a\u0010\u001d\u001a\u00020\u00082\u0008\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003\u00a2\u0006\u0004\u0008\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000c\u0010\u001f\u001a\u0004\u0008 \u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000e\u0010!\u001a\u0004\u0008\"\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0010\u0010#\u001a\u0004\u0008$\u0010\u0011R\u0017\u0010\t\u001a\u00020\u00088\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0012\u0010%\u001a\u0004\u0008&\u0010\u0013\u00a8\u0006\'"
    }
    d2 = {
        "Landroidx/compose/foundation/text/selection/c2;",
        "",
        "Landroidx/compose/foundation/text/m4;",
        "handle",
        "Lo0/g;",
        "position",
        "Landroidx/compose/foundation/text/selection/b2;",
        "anchor",
        "",
        "visible",
        "<init>",
        "(Landroidx/compose/foundation/text/m4;JLandroidx/compose/foundation/text/selection/b2;ZLkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "a",
        "()Landroidx/compose/foundation/text/m4;",
        "b",
        "()J",
        "c",
        "()Landroidx/compose/foundation/text/selection/b2;",
        "d",
        "()Z",
        "e",
        "(Landroidx/compose/foundation/text/m4;JLandroidx/compose/foundation/text/selection/b2;Z)Landroidx/compose/foundation/text/selection/c2;",
        "",
        "toString",
        "()Ljava/lang/String;",
        "",
        "hashCode",
        "()I",
        "other",
        "equals",
        "(Ljava/lang/Object;)Z",
        "Landroidx/compose/foundation/text/m4;",
        "h",
        "J",
        "i",
        "Landroidx/compose/foundation/text/selection/b2;",
        "g",
        "Z",
        "j",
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


# static fields
.field public static final e:I


# instance fields
.field private final a:Landroidx/compose/foundation/text/m4;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:J

.field private final c:Landroidx/compose/foundation/text/selection/b2;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Z


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private constructor <init>(Landroidx/compose/foundation/text/m4;JLandroidx/compose/foundation/text/selection/b2;Z)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/c2;->a:Landroidx/compose/foundation/text/m4;

    .line 4
    iput-wide p2, p0, Landroidx/compose/foundation/text/selection/c2;->b:J

    .line 5
    iput-object p4, p0, Landroidx/compose/foundation/text/selection/c2;->c:Landroidx/compose/foundation/text/selection/b2;

    .line 6
    iput-boolean p5, p0, Landroidx/compose/foundation/text/selection/c2;->d:Z

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/compose/foundation/text/m4;JLandroidx/compose/foundation/text/selection/b2;ZLkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p5}, Landroidx/compose/foundation/text/selection/c2;-><init>(Landroidx/compose/foundation/text/m4;JLandroidx/compose/foundation/text/selection/b2;Z)V

    return-void
.end method

.method public static f(Landroidx/compose/foundation/text/selection/c2;Landroidx/compose/foundation/text/m4;JLandroidx/compose/foundation/text/selection/b2;ZILjava/lang/Object;)Landroidx/compose/foundation/text/selection/c2;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p7, p6, 0x1

    .line 3
    if-eqz p7, :cond_0

    .line 5
    iget-object p1, p0, Landroidx/compose/foundation/text/selection/c2;->a:Landroidx/compose/foundation/text/m4;

    .line 7
    :cond_0
    and-int/lit8 p7, p6, 0x2

    .line 9
    if-eqz p7, :cond_1

    .line 11
    iget-wide p2, p0, Landroidx/compose/foundation/text/selection/c2;->b:J

    .line 13
    :cond_1
    and-int/lit8 p7, p6, 0x4

    .line 15
    if-eqz p7, :cond_2

    .line 17
    iget-object p4, p0, Landroidx/compose/foundation/text/selection/c2;->c:Landroidx/compose/foundation/text/selection/b2;

    .line 19
    :cond_2
    and-int/lit8 p6, p6, 0x8

    .line 21
    if-eqz p6, :cond_3

    .line 23
    iget-boolean p5, p0, Landroidx/compose/foundation/text/selection/c2;->d:Z

    .line 25
    :cond_3
    move p7, p5

    .line 26
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    move-object p6, p4

    .line 30
    move-wide p4, p2

    .line 31
    new-instance p2, Landroidx/compose/foundation/text/selection/c2;

    .line 33
    move-object p3, p1

    .line 34
    invoke-direct/range {p2 .. p7}, Landroidx/compose/foundation/text/selection/c2;-><init>(Landroidx/compose/foundation/text/m4;JLandroidx/compose/foundation/text/selection/b2;Z)V

    .line 37
    return-object p2
.end method


# virtual methods
.method public final a()Landroidx/compose/foundation/text/m4;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/c2;->a:Landroidx/compose/foundation/text/m4;

    .line 3
    return-object v0
.end method

.method public final b()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/foundation/text/selection/c2;->b:J

    .line 3
    return-wide v0
.end method

.method public final c()Landroidx/compose/foundation/text/selection/b2;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/c2;->c:Landroidx/compose/foundation/text/selection/b2;

    .line 3
    return-object v0
.end method

.method public final d()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/text/selection/c2;->d:Z

    .line 3
    return v0
.end method

.method public final e(Landroidx/compose/foundation/text/m4;JLandroidx/compose/foundation/text/selection/b2;Z)Landroidx/compose/foundation/text/selection/c2;
    .locals 6
    .param p1    # Landroidx/compose/foundation/text/m4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/foundation/text/selection/b2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/text/selection/c2;

    .line 3
    move-object v1, p1

    .line 4
    move-wide v2, p2

    .line 5
    move-object v4, p4

    .line 6
    move v5, p5

    .line 7
    invoke-direct/range {v0 .. v5}, Landroidx/compose/foundation/text/selection/c2;-><init>(Landroidx/compose/foundation/text/m4;JLandroidx/compose/foundation/text/selection/b2;Z)V

    .line 10
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 7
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
    instance-of v1, p1, Landroidx/compose/foundation/text/selection/c2;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Landroidx/compose/foundation/text/selection/c2;

    .line 13
    iget-object v1, p0, Landroidx/compose/foundation/text/selection/c2;->a:Landroidx/compose/foundation/text/m4;

    .line 15
    iget-object v3, p1, Landroidx/compose/foundation/text/selection/c2;->a:Landroidx/compose/foundation/text/m4;

    .line 17
    if-eq v1, v3, :cond_2

    .line 19
    return v2

    .line 20
    :cond_2
    iget-wide v3, p0, Landroidx/compose/foundation/text/selection/c2;->b:J

    .line 22
    iget-wide v5, p1, Landroidx/compose/foundation/text/selection/c2;->b:J

    .line 24
    invoke-static {v3, v4, v5, v6}, Lo0/g;->l(JJ)Z

    .line 27
    move-result v1

    .line 28
    if-nez v1, :cond_3

    .line 30
    return v2

    .line 31
    :cond_3
    iget-object v1, p0, Landroidx/compose/foundation/text/selection/c2;->c:Landroidx/compose/foundation/text/selection/b2;

    .line 33
    iget-object v3, p1, Landroidx/compose/foundation/text/selection/c2;->c:Landroidx/compose/foundation/text/selection/b2;

    .line 35
    if-eq v1, v3, :cond_4

    .line 37
    return v2

    .line 38
    :cond_4
    iget-boolean v1, p0, Landroidx/compose/foundation/text/selection/c2;->d:Z

    .line 40
    iget-boolean p1, p1, Landroidx/compose/foundation/text/selection/c2;->d:Z

    .line 42
    if-eq v1, p1, :cond_5

    .line 44
    return v2

    .line 45
    :cond_5
    return v0
.end method

.method public final g()Landroidx/compose/foundation/text/selection/b2;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/c2;->c:Landroidx/compose/foundation/text/selection/b2;

    .line 3
    return-object v0
.end method

.method public final h()Landroidx/compose/foundation/text/m4;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/c2;->a:Landroidx/compose/foundation/text/m4;

    .line 3
    return-object v0
.end method

.method public hashCode()I
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/c2;->a:Landroidx/compose/foundation/text/m4;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 9
    mul-int/2addr v0, v1

    .line 10
    iget-wide v2, p0, Landroidx/compose/foundation/text/selection/c2;->b:J

    .line 12
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/foundation/h4;->a(JII)I

    .line 15
    move-result v0

    .line 16
    iget-object v2, p0, Landroidx/compose/foundation/text/selection/c2;->c:Landroidx/compose/foundation/text/selection/b2;

    .line 18
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 21
    move-result v2

    .line 22
    add-int/2addr v2, v0

    .line 23
    mul-int/2addr v2, v1

    .line 24
    iget-boolean v0, p0, Landroidx/compose/foundation/text/selection/c2;->d:Z

    .line 26
    invoke-static {v0}, Ljava/lang/Boolean;->hashCode(Z)I

    .line 29
    move-result v0

    .line 30
    add-int/2addr v0, v2

    .line 31
    return v0
.end method

.method public final i()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/foundation/text/selection/c2;->b:J

    .line 3
    return-wide v0
.end method

.method public final j()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/text/selection/c2;->d:Z

    .line 3
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "SelectionHandleInfo(handle="

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Landroidx/compose/foundation/text/selection/c2;->a:Landroidx/compose/foundation/text/m4;

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 13
    const-string v1, ", position="

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    iget-wide v1, p0, Landroidx/compose/foundation/text/selection/c2;->b:J

    .line 20
    invoke-static {v1, v2}, Lo0/g;->z(J)Ljava/lang/String;

    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 27
    const-string v1, ", anchor="

    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    iget-object v1, p0, Landroidx/compose/foundation/text/selection/c2;->c:Landroidx/compose/foundation/text/selection/b2;

    .line 34
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 37
    const-string v1, ", visible="

    .line 39
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    iget-boolean v1, p0, Landroidx/compose/foundation/text/selection/c2;->d:Z

    .line 44
    const/16 v2, 0x29

    .line 46
    invoke-static {v0, v1, v2}, Landroidx/camera/core/impl/r3;->a(Ljava/lang/StringBuilder;ZC)Ljava/lang/String;

    .line 49
    move-result-object v0

    .line 50
    return-object v0
.end method
