.class public final Landroidx/compose/runtime/composer/gapbuffer/g;
.super Ljava/lang/Object;
.source "SlotTable.kt"

# interfaces
.implements Le0/d;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSlotTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/GapGroupSourceInformation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/SlotTableKt\n+ 4 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n*L\n1#1,4244:1\n1#2:4245\n926#3,8:4246\n916#3,7:4254\n106#4:4261\n35#4,5:4262\n107#4:4267\n*S KotlinDebug\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/GapGroupSourceInformation\n*L\n860#1:4246,8\n876#1:4254,7\n887#1:4261\n887#1:4262,5\n887#1:4267\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\r\u0008\u0001\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u000f\u0010\t\u001a\u00020\u0000H\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000c\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J%\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0016\u0010\u0008J\u0015\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u001d\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000c\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u001d\u0010\u001f\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u000c\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u001f\u0010 J%\u0010\"\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010!\u001a\u00020\u00022\u0006\u0010\u000c\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\"\u0010#J\u0015\u0010$\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0002\u00a2\u0006\u0004\u0008$\u0010\u0018J\u0015\u0010%\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010\u00a2\u0006\u0004\u0008%\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008&\u0010\'\u001a\u0004\u0008(\u0010)R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008*\u0010+\u001a\u0004\u0008,\u0010-\"\u0004\u0008.\u0010/R\u001a\u0010\u0006\u001a\u00020\u00028\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u00080\u0010\'\u001a\u0004\u00081\u0010)R6\u00108\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u000102j\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001`38\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\u00081\u00104\u001a\u0004\u0008&\u00105\"\u0004\u00086\u00107R\"\u0010=\u001a\u00020\u00128\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008,\u00109\u001a\u0004\u00080\u0010:\"\u0004\u0008;\u0010<R\"\u0010?\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u000e\u0010\'\u001a\u0004\u0008*\u0010)\"\u0004\u0008>\u0010\u0018\u00a8\u0006@"
    }
    d2 = {
        "Landroidx/compose/runtime/composer/gapbuffer/g;",
        "Le0/d;",
        "",
        "key",
        "",
        "sourceInformation",
        "dataStartOffset",
        "<init>",
        "(ILjava/lang/String;I)V",
        "k",
        "()Landroidx/compose/runtime/composer/gapbuffer/g;",
        "",
        "group",
        "",
        "f",
        "(Ljava/lang/Object;)V",
        "Landroidx/compose/runtime/composer/gapbuffer/e;",
        "anchor",
        "",
        "j",
        "(Landroidx/compose/runtime/composer/gapbuffer/e;)Z",
        "dataOffset",
        "s",
        "i",
        "(I)V",
        "Landroidx/compose/runtime/composer/gapbuffer/q;",
        "writer",
        "n",
        "(Landroidx/compose/runtime/composer/gapbuffer/q;I)V",
        "Landroidx/compose/runtime/composer/gapbuffer/n;",
        "table",
        "m",
        "(Landroidx/compose/runtime/composer/gapbuffer/n;I)V",
        "predecessor",
        "g",
        "(Landroidx/compose/runtime/composer/gapbuffer/q;II)V",
        "h",
        "l",
        "a",
        "I",
        "getKey",
        "()I",
        "b",
        "Ljava/lang/String;",
        "e",
        "()Ljava/lang/String;",
        "r",
        "(Ljava/lang/String;)V",
        "c",
        "d",
        "Ljava/util/ArrayList;",
        "Lkotlin/collections/ArrayList;",
        "Ljava/util/ArrayList;",
        "()Ljava/util/ArrayList;",
        "q",
        "(Ljava/util/ArrayList;)V",
        "groups",
        "Z",
        "()Z",
        "o",
        "(Z)V",
        "closed",
        "p",
        "dataEndOffset",
        "runtime"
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
        "SMAP\nSlotTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/GapGroupSourceInformation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/SlotTableKt\n+ 4 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n*L\n1#1,4244:1\n1#2:4245\n926#3,8:4246\n916#3,7:4254\n106#4:4261\n35#4,5:4262\n107#4:4267\n*S KotlinDebug\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/GapGroupSourceInformation\n*L\n860#1:4246,8\n876#1:4254,7\n887#1:4261\n887#1:4262,5\n887#1:4267\n*E\n"
    }
.end annotation


# static fields
.field public static final g:I = 0x8


# instance fields
.field private final a:I

.field private b:Ljava/lang/String;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final c:I

.field private d:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private e:Z

.field private f:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(ILjava/lang/String;I)V
    .locals 0
    .param p2    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/compose/runtime/composer/gapbuffer/g;->a:I

    .line 6
    iput-object p2, p0, Landroidx/compose/runtime/composer/gapbuffer/g;->b:Ljava/lang/String;

    .line 8
    iput p3, p0, Landroidx/compose/runtime/composer/gapbuffer/g;->c:I

    .line 10
    return-void
.end method

.method private final f(Ljava/lang/Object;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/g;->d:Ljava/util/ArrayList;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Ljava/util/ArrayList;

    .line 7
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 10
    :cond_0
    iput-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/g;->d:Ljava/util/ArrayList;

    .line 12
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 15
    return-void
.end method

.method private final j(Landroidx/compose/runtime/composer/gapbuffer/e;)Z
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/g;->d:Ljava/util/ArrayList;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_2

    .line 6
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 9
    move-result v2

    .line 10
    move v3, v1

    .line 11
    :goto_0
    if-ge v3, v2, :cond_2

    .line 13
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 16
    move-result-object v4

    .line 17
    invoke-static {v4, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 20
    move-result v5

    .line 21
    if-nez v5, :cond_1

    .line 23
    instance-of v5, v4, Landroidx/compose/runtime/composer/gapbuffer/g;

    .line 25
    if-eqz v5, :cond_0

    .line 27
    check-cast v4, Landroidx/compose/runtime/composer/gapbuffer/g;

    .line 29
    invoke-direct {v4, p1}, Landroidx/compose/runtime/composer/gapbuffer/g;->j(Landroidx/compose/runtime/composer/gapbuffer/e;)Z

    .line 32
    move-result v4

    .line 33
    if-eqz v4, :cond_0

    .line 35
    goto :goto_1

    .line 36
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    :goto_1
    const/4 p1, 0x1

    .line 40
    return p1

    .line 41
    :cond_2
    return v1
.end method

.method private final k()Landroidx/compose/runtime/composer/gapbuffer/g;
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/g;->d:Ljava/util/ArrayList;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_1

    .line 6
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 9
    move-result v2

    .line 10
    add-int/lit8 v2, v2, -0x1

    .line 12
    :goto_0
    if-ltz v2, :cond_1

    .line 14
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 17
    move-result-object v3

    .line 18
    instance-of v4, v3, Landroidx/compose/runtime/composer/gapbuffer/g;

    .line 20
    if-eqz v4, :cond_0

    .line 22
    move-object v4, v3

    .line 23
    check-cast v4, Landroidx/compose/runtime/composer/gapbuffer/g;

    .line 25
    iget-boolean v4, v4, Landroidx/compose/runtime/composer/gapbuffer/g;->e:Z

    .line 27
    if-nez v4, :cond_0

    .line 29
    goto :goto_1

    .line 30
    :cond_0
    add-int/lit8 v2, v2, -0x1

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    move-object v3, v1

    .line 34
    :goto_1
    instance-of v0, v3, Landroidx/compose/runtime/composer/gapbuffer/g;

    .line 36
    if-eqz v0, :cond_2

    .line 38
    move-object v1, v3

    .line 39
    check-cast v1, Landroidx/compose/runtime/composer/gapbuffer/g;

    .line 41
    :cond_2
    if-eqz v1, :cond_3

    .line 43
    invoke-direct {v1}, Landroidx/compose/runtime/composer/gapbuffer/g;->k()Landroidx/compose/runtime/composer/gapbuffer/g;

    .line 46
    move-result-object v0

    .line 47
    if-eqz v0, :cond_3

    .line 49
    return-object v0

    .line 50
    :cond_3
    return-object p0
.end method


# virtual methods
.method public a()Ljava/util/ArrayList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/g;->d:Ljava/util/ArrayList;

    .line 3
    return-object v0
.end method

.method public b()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/g;->f:I

    .line 3
    return v0
.end method

.method public c()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/runtime/composer/gapbuffer/g;->e:Z

    .line 3
    return v0
.end method

.method public d()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/g;->c:I

    .line 3
    return v0
.end method

.method public e()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/g;->b:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final g(Landroidx/compose/runtime/composer/gapbuffer/q;II)V
    .locals 5
    .param p1    # Landroidx/compose/runtime/composer/gapbuffer/q;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/g;->d:Ljava/util/ArrayList;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Ljava/util/ArrayList;

    .line 7
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 10
    iput-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/g;->d:Ljava/util/ArrayList;

    .line 12
    :cond_0
    const/4 v1, 0x0

    .line 13
    if-ltz p2, :cond_3

    .line 15
    invoke-virtual {p1, p2}, Landroidx/compose/runtime/composer/gapbuffer/q;->Q1(I)Landroidx/compose/runtime/composer/gapbuffer/e;

    .line 18
    move-result-object p2

    .line 19
    if-eqz p2, :cond_3

    .line 21
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 24
    move-result v2

    .line 25
    :goto_0
    if-ge v1, v2, :cond_2

    .line 27
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 30
    move-result-object v3

    .line 31
    invoke-static {v3, p2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 34
    move-result v4

    .line 35
    if-nez v4, :cond_3

    .line 37
    instance-of v4, v3, Landroidx/compose/runtime/composer/gapbuffer/g;

    .line 39
    if-eqz v4, :cond_1

    .line 41
    check-cast v3, Landroidx/compose/runtime/composer/gapbuffer/g;

    .line 43
    invoke-direct {v3, p2}, Landroidx/compose/runtime/composer/gapbuffer/g;->j(Landroidx/compose/runtime/composer/gapbuffer/e;)Z

    .line 46
    move-result v3

    .line 47
    if-eqz v3, :cond_1

    .line 49
    goto :goto_1

    .line 50
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 52
    goto :goto_0

    .line 53
    :cond_2
    const/4 v1, -0x1

    .line 54
    :cond_3
    :goto_1
    invoke-virtual {p1, p3}, Landroidx/compose/runtime/composer/gapbuffer/q;->C(I)Landroidx/compose/runtime/composer/gapbuffer/e;

    .line 57
    move-result-object p1

    .line 58
    invoke-virtual {v0, v1, p1}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 61
    return-void
.end method

.method public getKey()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/g;->a:I

    .line 3
    return v0
.end method

.method public final h(I)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/compose/runtime/composer/gapbuffer/g;->e:Z

    .line 4
    iput p1, p0, Landroidx/compose/runtime/composer/gapbuffer/g;->f:I

    .line 6
    return-void
.end method

.method public final i(I)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/runtime/composer/gapbuffer/g;->k()Landroidx/compose/runtime/composer/gapbuffer/g;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Landroidx/compose/runtime/composer/gapbuffer/g;->h(I)V

    .line 8
    return-void
.end method

.method public final l(Landroidx/compose/runtime/composer/gapbuffer/e;)Z
    .locals 5
    .param p1    # Landroidx/compose/runtime/composer/gapbuffer/e;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/g;->d:Ljava/util/ArrayList;

    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_3

    .line 6
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 9
    move-result v2

    .line 10
    sub-int/2addr v2, v1

    .line 11
    :goto_0
    if-ltz v2, :cond_2

    .line 13
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 16
    move-result-object v3

    .line 17
    instance-of v4, v3, Landroidx/compose/runtime/composer/gapbuffer/e;

    .line 19
    if-eqz v4, :cond_0

    .line 21
    invoke-static {v3, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 24
    move-result v3

    .line 25
    if-eqz v3, :cond_1

    .line 27
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 30
    goto :goto_1

    .line 31
    :cond_0
    instance-of v4, v3, Landroidx/compose/runtime/composer/gapbuffer/g;

    .line 33
    if-eqz v4, :cond_1

    .line 35
    check-cast v3, Landroidx/compose/runtime/composer/gapbuffer/g;

    .line 37
    invoke-virtual {v3, p1}, Landroidx/compose/runtime/composer/gapbuffer/g;->l(Landroidx/compose/runtime/composer/gapbuffer/e;)Z

    .line 40
    move-result v3

    .line 41
    if-nez v3, :cond_1

    .line 43
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 46
    :cond_1
    :goto_1
    add-int/lit8 v2, v2, -0x1

    .line 48
    goto :goto_0

    .line 49
    :cond_2
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 52
    move-result p1

    .line 53
    if-eqz p1, :cond_3

    .line 55
    const/4 p1, 0x0

    .line 56
    iput-object p1, p0, Landroidx/compose/runtime/composer/gapbuffer/g;->d:Ljava/util/ArrayList;

    .line 58
    const/4 p1, 0x0

    .line 59
    return p1

    .line 60
    :cond_3
    return v1
.end method

.method public final m(Landroidx/compose/runtime/composer/gapbuffer/n;I)V
    .locals 1
    .param p1    # Landroidx/compose/runtime/composer/gapbuffer/n;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/runtime/composer/gapbuffer/g;->k()Landroidx/compose/runtime/composer/gapbuffer/g;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1, p2}, Landroidx/compose/runtime/composer/gapbuffer/n;->Y(I)Landroidx/compose/runtime/composer/gapbuffer/e;

    .line 8
    move-result-object p1

    .line 9
    invoke-direct {v0, p1}, Landroidx/compose/runtime/composer/gapbuffer/g;->f(Ljava/lang/Object;)V

    .line 12
    return-void
.end method

.method public final n(Landroidx/compose/runtime/composer/gapbuffer/q;I)V
    .locals 1
    .param p1    # Landroidx/compose/runtime/composer/gapbuffer/q;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/runtime/composer/gapbuffer/g;->k()Landroidx/compose/runtime/composer/gapbuffer/g;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1, p2}, Landroidx/compose/runtime/composer/gapbuffer/q;->C(I)Landroidx/compose/runtime/composer/gapbuffer/e;

    .line 8
    move-result-object p1

    .line 9
    invoke-direct {v0, p1}, Landroidx/compose/runtime/composer/gapbuffer/g;->f(Ljava/lang/Object;)V

    .line 12
    return-void
.end method

.method public o(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/runtime/composer/gapbuffer/g;->e:Z

    .line 3
    return-void
.end method

.method public p(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/runtime/composer/gapbuffer/g;->f:I

    .line 3
    return-void
.end method

.method public q(Ljava/util/ArrayList;)V
    .locals 0
    .param p1    # Ljava/util/ArrayList;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/runtime/composer/gapbuffer/g;->d:Ljava/util/ArrayList;

    .line 3
    return-void
.end method

.method public r(Ljava/lang/String;)V
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/runtime/composer/gapbuffer/g;->b:Ljava/lang/String;

    .line 3
    return-void
.end method

.method public final s(ILjava/lang/String;I)V
    .locals 2
    .param p2    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/runtime/composer/gapbuffer/g;->k()Landroidx/compose/runtime/composer/gapbuffer/g;

    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Landroidx/compose/runtime/composer/gapbuffer/g;

    .line 7
    invoke-direct {v1, p1, p2, p3}, Landroidx/compose/runtime/composer/gapbuffer/g;-><init>(ILjava/lang/String;I)V

    .line 10
    invoke-direct {v0, v1}, Landroidx/compose/runtime/composer/gapbuffer/g;->f(Ljava/lang/Object;)V

    .line 13
    return-void
.end method
