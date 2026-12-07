.class public final Landroidx/paging/m2;
.super Ljava/lang/Object;
.source "PageStore.kt"

# interfaces
.implements Landroidx/paging/a4;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/paging/m2$a;,
        Landroidx/paging/m2$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Landroidx/paging/a4<",
        "TT;>;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nPageStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageStore.kt\nandroidx/paging/PageStore\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,290:1\n1#2:291\n1374#3:292\n1460#3,5:293\n1374#3:298\n1460#3,5:299\n1374#3:304\n1460#3,5:305\n12667#4,2:310\n*S KotlinDebug\n*F\n+ 1 PageStore.kt\nandroidx/paging/PageStore\n*L\n80#1:292\n80#1:293,5\n172#1:298\n172#1:299,5\n187#1:304\n187#1:305,5\n204#1:310,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0010!\n\u0002\u0008\u000f\u0008\u0000\u0018\u0000 B*\u0008\u0008\u0000\u0010\u0002*\u00020\u00012\u0008\u0012\u0004\u0012\u00028\u00000\u0003:\u0001;B+\u0012\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\u00050\u0004\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\n\u0010\u000bB\u0017\u0008\u0016\u0012\u000c\u0010\r\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u000c\u00a2\u0006\u0004\u0008\n\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\u0007*\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\u00050\u0004H\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J#\u0010\u0017\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00162\u000c\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u000cH\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0019H\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ#\u0010\u001f\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00162\u000c\u0010\u001e\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u001dH\u0002\u00a2\u0006\u0004\u0008\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0016\u00a2\u0006\u0004\u0008\"\u0010#J\u0017\u0010$\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u000f\u001a\u00020\u0007\u00a2\u0006\u0004\u0008$\u0010%J\u0013\u0010\'\u001a\u0008\u0012\u0004\u0012\u00028\u00000&\u00a2\u0006\u0004\u0008\'\u0010(J\u0017\u0010)\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008)\u0010%J!\u0010,\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00162\u000c\u0010+\u001a\u0008\u0012\u0004\u0012\u00028\u00000*\u00a2\u0006\u0004\u0008,\u0010-J\r\u0010/\u001a\u00020.\u00a2\u0006\u0004\u0008/\u00100J\u0015\u00102\u001a\u0002012\u0006\u0010\u000f\u001a\u00020\u0007\u00a2\u0006\u0004\u00082\u00103J\u001a\u00106\u001a\u0002052\u0008\u00104\u001a\u0004\u0018\u00010\u0001H\u0096\u0002\u00a2\u0006\u0004\u00086\u00107J\u000f\u00108\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u00088\u00109R \u0010\u0006\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\u00050:8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008;\u0010<R$\u0010@\u001a\u00020\u00072\u0006\u0010=\u001a\u00020\u00078\u0016@RX\u0096\u000e\u00a2\u0006\u000c\n\u0004\u0008>\u0010?\u001a\u0004\u0008>\u00109R$\u0010\u0008\u001a\u00020\u00072\u0006\u0010=\u001a\u00020\u00078\u0016@RX\u0096\u000e\u00a2\u0006\u000c\n\u0004\u0008A\u0010?\u001a\u0004\u0008A\u00109R$\u0010\t\u001a\u00020\u00072\u0006\u0010=\u001a\u00020\u00078\u0016@RX\u0096\u000e\u00a2\u0006\u000c\n\u0004\u0008\u0011\u0010?\u001a\u0004\u0008B\u00109R\u0014\u0010D\u001a\u00020\u00078BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008C\u00109R\u0014\u0010F\u001a\u00020\u00078BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008E\u00109R\u0014\u0010H\u001a\u00020\u00078VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008G\u00109\u00a8\u0006I"
    }
    d2 = {
        "Landroidx/paging/m2;",
        "",
        "T",
        "Landroidx/paging/a4;",
        "",
        "Landroidx/paging/h5;",
        "pages",
        "",
        "placeholdersBefore",
        "placeholdersAfter",
        "<init>",
        "(Ljava/util/List;II)V",
        "Landroidx/paging/b2$b;",
        "insertEvent",
        "(Landroidx/paging/b2$b;)V",
        "index",
        "",
        "d",
        "(I)V",
        "i",
        "(Ljava/util/List;)I",
        "insert",
        "Landroidx/paging/m3;",
        "o",
        "(Landroidx/paging/b2$b;)Landroidx/paging/m3;",
        "Lkotlin/ranges/IntRange;",
        "pageOffsetsToDrop",
        "h",
        "(Lkotlin/ranges/IntRange;)I",
        "Landroidx/paging/b2$a;",
        "drop",
        "g",
        "(Landroidx/paging/b2$a;)Landroidx/paging/m3;",
        "",
        "toString",
        "()Ljava/lang/String;",
        "j",
        "(I)Ljava/lang/Object;",
        "Landroidx/paging/c1;",
        "q",
        "()Landroidx/paging/c1;",
        "getItem",
        "Landroidx/paging/b2;",
        "pageEvent",
        "p",
        "(Landroidx/paging/b2;)Landroidx/paging/m3;",
        "Landroidx/paging/k5$b;",
        "n",
        "()Landroidx/paging/k5$b;",
        "Landroidx/paging/k5$a;",
        "f",
        "(I)Landroidx/paging/k5$a;",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "hashCode",
        "()I",
        "",
        "a",
        "Ljava/util/List;",
        "value",
        "b",
        "I",
        "dataCount",
        "c",
        "e",
        "k",
        "originalPageOffsetFirst",
        "l",
        "originalPageOffsetLast",
        "m",
        "size",
        "paging-common"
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
        "SMAP\nPageStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageStore.kt\nandroidx/paging/PageStore\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,290:1\n1#2:291\n1374#3:292\n1460#3,5:293\n1374#3:298\n1460#3,5:299\n1374#3:304\n1460#3,5:305\n12667#4,2:310\n*S KotlinDebug\n*F\n+ 1 PageStore.kt\nandroidx/paging/PageStore\n*L\n80#1:292\n80#1:293,5\n172#1:298\n172#1:299,5\n187#1:304\n187#1:305,5\n204#1:310,2\n*E\n"
    }
.end annotation


# static fields
.field public static final e:Landroidx/paging/m2$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final f:Landroidx/paging/m2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/m2<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private final a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/paging/h5<",
            "TT;>;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private b:I

.field private c:I

.field private d:I


# direct methods
.method static constructor <clinit>()V
    .locals 9

    .prologue
    .line 1
    new-instance v0, Landroidx/paging/m2$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/paging/m2;->e:Landroidx/paging/m2$a;

    .line 8
    new-instance v0, Landroidx/paging/m2;

    .line 10
    sget-object v1, Landroidx/paging/b2$b;->g:Landroidx/paging/b2$b$a;

    .line 12
    sget-object v2, Landroidx/paging/h5;->e:Landroidx/paging/h5$a;

    .line 14
    invoke-virtual {v2}, Landroidx/paging/h5$a;->a()Landroidx/paging/h5;

    .line 17
    move-result-object v2

    .line 18
    invoke-static {v2}, Lkotlin/collections/CollectionsKt;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 21
    move-result-object v2

    .line 22
    new-instance v5, Landroidx/paging/q1;

    .line 24
    sget-object v3, Landroidx/paging/o1$c;->b:Landroidx/paging/o1$c$a;

    .line 26
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    invoke-static {}, Landroidx/paging/o1$c;->c()Landroidx/paging/o1$c;

    .line 32
    move-result-object v4

    .line 33
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    invoke-static {}, Landroidx/paging/o1$c;->b()Landroidx/paging/o1$c;

    .line 39
    move-result-object v6

    .line 40
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    invoke-static {}, Landroidx/paging/o1$c;->b()Landroidx/paging/o1$c;

    .line 46
    move-result-object v3

    .line 47
    invoke-direct {v5, v4, v6, v3}, Landroidx/paging/q1;-><init>(Landroidx/paging/o1;Landroidx/paging/o1;Landroidx/paging/o1;)V

    .line 50
    const/16 v7, 0x10

    .line 52
    const/4 v8, 0x0

    .line 53
    const/4 v3, 0x0

    .line 54
    const/4 v4, 0x0

    .line 55
    const/4 v6, 0x0

    .line 56
    invoke-static/range {v1 .. v8}, Landroidx/paging/b2$b$a;->f(Landroidx/paging/b2$b$a;Ljava/util/List;IILandroidx/paging/q1;Landroidx/paging/q1;ILjava/lang/Object;)Landroidx/paging/b2$b;

    .line 59
    move-result-object v1

    .line 60
    invoke-direct {v0, v1}, Landroidx/paging/m2;-><init>(Landroidx/paging/b2$b;)V

    .line 63
    sput-object v0, Landroidx/paging/m2;->f:Landroidx/paging/m2;

    .line 65
    return-void
.end method

.method public constructor <init>(Landroidx/paging/b2$b;)V
    .locals 2
    .param p1    # Landroidx/paging/b2$b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/b2$b<",
            "TT;>;)V"
        }
    .end annotation

    .prologue
    const-string v0, "insertEvent"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p1}, Landroidx/paging/b2$b;->q()Ljava/util/List;

    move-result-object v0

    .line 7
    invoke-virtual {p1}, Landroidx/paging/b2$b;->s()I

    move-result v1

    .line 8
    invoke-virtual {p1}, Landroidx/paging/b2$b;->r()I

    move-result p1

    .line 9
    invoke-direct {p0, v0, v1, p1}, Landroidx/paging/m2;-><init>(Ljava/util/List;II)V

    return-void
.end method

.method public constructor <init>(Ljava/util/List;II)V
    .locals 1
    .param p1    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/paging/h5<",
            "TT;>;>;II)V"
        }
    .end annotation

    .prologue
    const-string v0, "pages"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    move-object v0, p1

    check-cast v0, Ljava/util/Collection;

    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->d6(Ljava/util/Collection;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Landroidx/paging/m2;->a:Ljava/util/List;

    .line 3
    invoke-direct {p0, p1}, Landroidx/paging/m2;->i(Ljava/util/List;)I

    move-result p1

    iput p1, p0, Landroidx/paging/m2;->b:I

    .line 4
    iput p2, p0, Landroidx/paging/m2;->c:I

    .line 5
    iput p3, p0, Landroidx/paging/m2;->d:I

    return-void
.end method

.method public static final synthetic a()Landroidx/paging/m2;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/paging/m2;->f:Landroidx/paging/m2;

    .line 3
    return-object v0
.end method

.method private final d(I)V
    .locals 3

    .prologue
    .line 1
    if-ltz p1, :cond_0

    .line 3
    invoke-virtual {p0}, Landroidx/paging/m2;->m()I

    .line 6
    move-result v0

    .line 7
    if-ge p1, v0, :cond_0

    .line 9
    return-void

    .line 10
    :cond_0
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    .line 12
    const-string v1, "Index: "

    .line 14
    const-string v2, ", Size: "

    .line 16
    invoke-static {v1, p1, v2}, Landroidx/camera/camera2/internal/o3;->a(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p0}, Landroidx/paging/m2;->m()I

    .line 23
    move-result v1

    .line 24
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 27
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    move-result-object p1

    .line 31
    invoke-direct {v0, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 34
    throw v0
.end method

.method private final g(Landroidx/paging/b2$a;)Landroidx/paging/m3;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/b2$a<",
            "TT;>;)",
            "Landroidx/paging/m3<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lkotlin/ranges/IntRange;

    .line 3
    invoke-virtual {p1}, Landroidx/paging/b2$a;->o()I

    .line 6
    move-result v1

    .line 7
    invoke-virtual {p1}, Landroidx/paging/b2$a;->n()I

    .line 10
    move-result v2

    .line 11
    const/4 v3, 0x1

    .line 12
    invoke-direct {v0, v1, v2, v3}, Lkotlin/ranges/IntProgression;-><init>(III)V

    .line 15
    invoke-direct {p0, v0}, Landroidx/paging/m2;->h(Lkotlin/ranges/IntRange;)I

    .line 18
    move-result v0

    .line 19
    iget v1, p0, Landroidx/paging/m2;->b:I

    .line 21
    sub-int/2addr v1, v0

    .line 22
    iput v1, p0, Landroidx/paging/m2;->b:I

    .line 24
    invoke-virtual {p1}, Landroidx/paging/b2$a;->m()Landroidx/paging/r1;

    .line 27
    move-result-object v1

    .line 28
    sget-object v2, Landroidx/paging/r1;->PREPEND:Landroidx/paging/r1;

    .line 30
    if-ne v1, v2, :cond_0

    .line 32
    iget v1, p0, Landroidx/paging/m2;->c:I

    .line 34
    invoke-virtual {p1}, Landroidx/paging/b2$a;->q()I

    .line 37
    move-result p1

    .line 38
    iput p1, p0, Landroidx/paging/m2;->c:I

    .line 40
    new-instance v2, Landroidx/paging/m3$c;

    .line 42
    invoke-direct {v2, v0, p1, v1}, Landroidx/paging/m3$c;-><init>(III)V

    .line 45
    return-object v2

    .line 46
    :cond_0
    iget v1, p0, Landroidx/paging/m2;->d:I

    .line 48
    invoke-virtual {p1}, Landroidx/paging/b2$a;->q()I

    .line 51
    move-result v2

    .line 52
    iput v2, p0, Landroidx/paging/m2;->d:I

    .line 54
    new-instance v2, Landroidx/paging/m3$b;

    .line 56
    iget v3, p0, Landroidx/paging/m2;->c:I

    .line 58
    iget v4, p0, Landroidx/paging/m2;->b:I

    .line 60
    add-int/2addr v3, v4

    .line 61
    invoke-virtual {p1}, Landroidx/paging/b2$a;->q()I

    .line 64
    move-result p1

    .line 65
    invoke-direct {v2, v3, v0, p1, v1}, Landroidx/paging/m3$b;-><init>(IIII)V

    .line 68
    return-object v2
.end method

.method private final h(Lkotlin/ranges/IntRange;)I
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/m2;->a:Ljava/util/List;

    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    move v2, v1

    .line 9
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    move-result v3

    .line 13
    if-eqz v3, :cond_2

    .line 15
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    move-result-object v3

    .line 19
    check-cast v3, Landroidx/paging/h5;

    .line 21
    invoke-virtual {v3}, Landroidx/paging/h5;->j()[I

    .line 24
    move-result-object v4

    .line 25
    array-length v5, v4

    .line 26
    move v6, v1

    .line 27
    :goto_1
    if-ge v6, v5, :cond_0

    .line 29
    aget v7, v4, v6

    .line 31
    invoke-virtual {p1, v7}, Lkotlin/ranges/IntRange;->q(I)Z

    .line 34
    move-result v7

    .line 35
    if-eqz v7, :cond_1

    .line 37
    invoke-virtual {v3}, Landroidx/paging/h5;->g()Ljava/util/List;

    .line 40
    move-result-object v3

    .line 41
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 44
    move-result v3

    .line 45
    add-int/2addr v2, v3

    .line 46
    invoke-interface {v0}, Ljava/util/Iterator;->remove()V

    .line 49
    goto :goto_0

    .line 50
    :cond_1
    add-int/lit8 v6, v6, 0x1

    .line 52
    goto :goto_1

    .line 53
    :cond_2
    return v2
.end method

.method private final i(Ljava/util/List;)I
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/paging/h5<",
            "TT;>;>;)I"
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Ljava/lang/Iterable;

    .line 3
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 6
    move-result-object p1

    .line 7
    const/4 v0, 0x0

    .line 8
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_0

    .line 14
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    move-result-object v1

    .line 18
    check-cast v1, Landroidx/paging/h5;

    .line 20
    invoke-virtual {v1}, Landroidx/paging/h5;->g()Ljava/util/List;

    .line 23
    move-result-object v1

    .line 24
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 27
    move-result v1

    .line 28
    add-int/2addr v0, v1

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    return v0
.end method

.method private final k()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/m2;->a:Ljava/util/List;

    .line 3
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->G2(Ljava/util/List;)Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/paging/h5;

    .line 9
    invoke-virtual {v0}, Landroidx/paging/h5;->j()[I

    .line 12
    move-result-object v0

    .line 13
    invoke-static {v0}, Lkotlin/collections/ArraysKt;->En([I)Ljava/lang/Integer;

    .line 16
    move-result-object v0

    .line 17
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 20
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 23
    move-result v0

    .line 24
    return v0
.end method

.method private final l()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/m2;->a:Ljava/util/List;

    .line 3
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->u3(Ljava/util/List;)Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/paging/h5;

    .line 9
    invoke-virtual {v0}, Landroidx/paging/h5;->j()[I

    .line 12
    move-result-object v0

    .line 13
    invoke-static {v0}, Lkotlin/collections/ArraysKt;->gl([I)Ljava/lang/Integer;

    .line 16
    move-result-object v0

    .line 17
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 20
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 23
    move-result v0

    .line 24
    return v0
.end method

.method private final o(Landroidx/paging/b2$b;)Landroidx/paging/m3;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/b2$b<",
            "TT;>;)",
            "Landroidx/paging/m3<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/paging/b2$b;->q()Ljava/util/List;

    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, v0}, Landroidx/paging/m2;->i(Ljava/util/List;)I

    .line 8
    move-result v0

    .line 9
    invoke-virtual {p1}, Landroidx/paging/b2$b;->o()Landroidx/paging/r1;

    .line 12
    move-result-object v1

    .line 13
    sget-object v2, Landroidx/paging/m2$b;->a:[I

    .line 15
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 18
    move-result v1

    .line 19
    aget v1, v2, v1

    .line 21
    const/4 v2, 0x1

    .line 22
    if-eq v1, v2, :cond_4

    .line 24
    const/4 v2, 0x2

    .line 25
    if-eq v1, v2, :cond_2

    .line 27
    const/4 v2, 0x3

    .line 28
    if-ne v1, v2, :cond_1

    .line 30
    iget v1, p0, Landroidx/paging/m2;->d:I

    .line 32
    iget v2, p0, Landroidx/paging/m2;->b:I

    .line 34
    iget-object v3, p0, Landroidx/paging/m2;->a:Ljava/util/List;

    .line 36
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 39
    move-result v4

    .line 40
    invoke-virtual {p1}, Landroidx/paging/b2$b;->q()Ljava/util/List;

    .line 43
    move-result-object v5

    .line 44
    check-cast v5, Ljava/util/Collection;

    .line 46
    invoke-interface {v3, v4, v5}, Ljava/util/List;->addAll(ILjava/util/Collection;)Z

    .line 49
    iget v3, p0, Landroidx/paging/m2;->b:I

    .line 51
    add-int/2addr v3, v0

    .line 52
    iput v3, p0, Landroidx/paging/m2;->b:I

    .line 54
    invoke-virtual {p1}, Landroidx/paging/b2$b;->r()I

    .line 57
    move-result v0

    .line 58
    iput v0, p0, Landroidx/paging/m2;->d:I

    .line 60
    iget v0, p0, Landroidx/paging/m2;->c:I

    .line 62
    add-int/2addr v0, v2

    .line 63
    invoke-virtual {p1}, Landroidx/paging/b2$b;->q()Ljava/util/List;

    .line 66
    move-result-object p1

    .line 67
    check-cast p1, Ljava/lang/Iterable;

    .line 69
    new-instance v2, Ljava/util/ArrayList;

    .line 71
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 74
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 77
    move-result-object p1

    .line 78
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 81
    move-result v3

    .line 82
    if-eqz v3, :cond_0

    .line 84
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 87
    move-result-object v3

    .line 88
    check-cast v3, Landroidx/paging/h5;

    .line 90
    invoke-virtual {v3}, Landroidx/paging/h5;->g()Ljava/util/List;

    .line 93
    move-result-object v3

    .line 94
    check-cast v3, Ljava/lang/Iterable;

    .line 96
    invoke-static {v2, v3}, Lkotlin/collections/CollectionsKt;->s0(Ljava/util/Collection;Ljava/lang/Iterable;)Z

    .line 99
    goto :goto_0

    .line 100
    :cond_0
    iget p1, p0, Landroidx/paging/m2;->d:I

    .line 102
    new-instance v3, Landroidx/paging/m3$a;

    .line 104
    invoke-direct {v3, v0, v2, p1, v1}, Landroidx/paging/m3$a;-><init>(ILjava/util/List;II)V

    .line 107
    return-object v3

    .line 108
    :cond_1
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    .line 110
    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 113
    throw p1

    .line 114
    :cond_2
    iget v1, p0, Landroidx/paging/m2;->c:I

    .line 116
    iget-object v2, p0, Landroidx/paging/m2;->a:Ljava/util/List;

    .line 118
    invoke-virtual {p1}, Landroidx/paging/b2$b;->q()Ljava/util/List;

    .line 121
    move-result-object v3

    .line 122
    check-cast v3, Ljava/util/Collection;

    .line 124
    const/4 v4, 0x0

    .line 125
    invoke-interface {v2, v4, v3}, Ljava/util/List;->addAll(ILjava/util/Collection;)Z

    .line 128
    iget v2, p0, Landroidx/paging/m2;->b:I

    .line 130
    add-int/2addr v2, v0

    .line 131
    iput v2, p0, Landroidx/paging/m2;->b:I

    .line 133
    invoke-virtual {p1}, Landroidx/paging/b2$b;->s()I

    .line 136
    move-result v0

    .line 137
    iput v0, p0, Landroidx/paging/m2;->c:I

    .line 139
    invoke-virtual {p1}, Landroidx/paging/b2$b;->q()Ljava/util/List;

    .line 142
    move-result-object p1

    .line 143
    check-cast p1, Ljava/lang/Iterable;

    .line 145
    new-instance v0, Ljava/util/ArrayList;

    .line 147
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 150
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 153
    move-result-object p1

    .line 154
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 157
    move-result v2

    .line 158
    if-eqz v2, :cond_3

    .line 160
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 163
    move-result-object v2

    .line 164
    check-cast v2, Landroidx/paging/h5;

    .line 166
    invoke-virtual {v2}, Landroidx/paging/h5;->g()Ljava/util/List;

    .line 169
    move-result-object v2

    .line 170
    check-cast v2, Ljava/lang/Iterable;

    .line 172
    invoke-static {v0, v2}, Lkotlin/collections/CollectionsKt;->s0(Ljava/util/Collection;Ljava/lang/Iterable;)Z

    .line 175
    goto :goto_1

    .line 176
    :cond_3
    iget p1, p0, Landroidx/paging/m2;->c:I

    .line 178
    new-instance v2, Landroidx/paging/m3$d;

    .line 180
    invoke-direct {v2, v0, p1, v1}, Landroidx/paging/m3$d;-><init>(Ljava/util/List;II)V

    .line 183
    return-object v2

    .line 184
    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 186
    const-string v0, "Paging received a refresh event in the middle of an actively loading generation\nof PagingData. If you see this exception, it is most likely a bug in the library.\nPlease file a bug so we can fix it at:\nhttps://issuetracker.google.com/issues/new?component=413106"

    .line 188
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 191
    throw p1
.end method


# virtual methods
.method public b()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/paging/m2;->b:I

    .line 3
    return v0
.end method

.method public c()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/paging/m2;->c:I

    .line 3
    return v0
.end method

.method public e()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/paging/m2;->d:I

    .line 3
    return v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 3
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Landroidx/paging/m2;

    .line 7
    if-nez v1, :cond_1

    .line 9
    return v0

    .line 10
    :cond_1
    invoke-direct {p0}, Landroidx/paging/m2;->k()I

    .line 13
    move-result v1

    .line 14
    check-cast p1, Landroidx/paging/m2;

    .line 16
    invoke-direct {p1}, Landroidx/paging/m2;->k()I

    .line 19
    move-result v2

    .line 20
    if-ne v1, v2, :cond_2

    .line 22
    invoke-direct {p0}, Landroidx/paging/m2;->l()I

    .line 25
    move-result v1

    .line 26
    invoke-direct {p1}, Landroidx/paging/m2;->l()I

    .line 29
    move-result v2

    .line 30
    if-ne v1, v2, :cond_2

    .line 32
    iget v1, p0, Landroidx/paging/m2;->c:I

    .line 34
    iget v2, p1, Landroidx/paging/m2;->c:I

    .line 36
    if-ne v1, v2, :cond_2

    .line 38
    iget v1, p0, Landroidx/paging/m2;->d:I

    .line 40
    iget v2, p1, Landroidx/paging/m2;->d:I

    .line 42
    if-ne v1, v2, :cond_2

    .line 44
    iget-object v1, p0, Landroidx/paging/m2;->a:Ljava/util/List;

    .line 46
    iget-object p1, p1, Landroidx/paging/m2;->a:Ljava/util/List;

    .line 48
    invoke-static {v1, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 51
    move-result p1

    .line 52
    if-eqz p1, :cond_2

    .line 54
    const/4 p1, 0x1

    .line 55
    return p1

    .line 56
    :cond_2
    return v0
.end method

.method public final f(I)Landroidx/paging/k5$a;
    .locals 8
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/paging/m2;->c:I

    .line 3
    sub-int v0, p1, v0

    .line 5
    const/4 v1, 0x0

    .line 6
    move v3, v0

    .line 7
    :goto_0
    iget-object v0, p0, Landroidx/paging/m2;->a:Ljava/util/List;

    .line 9
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Landroidx/paging/h5;

    .line 15
    invoke-virtual {v0}, Landroidx/paging/h5;->g()Ljava/util/List;

    .line 18
    move-result-object v0

    .line 19
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 22
    move-result v0

    .line 23
    if-lt v3, v0, :cond_0

    .line 25
    iget-object v0, p0, Landroidx/paging/m2;->a:Ljava/util/List;

    .line 27
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 30
    move-result v0

    .line 31
    if-ge v1, v0, :cond_0

    .line 33
    iget-object v0, p0, Landroidx/paging/m2;->a:Ljava/util/List;

    .line 35
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 38
    move-result-object v0

    .line 39
    check-cast v0, Landroidx/paging/h5;

    .line 41
    invoke-virtual {v0}, Landroidx/paging/h5;->g()Ljava/util/List;

    .line 44
    move-result-object v0

    .line 45
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 48
    move-result v0

    .line 49
    sub-int/2addr v3, v0

    .line 50
    add-int/lit8 v1, v1, 0x1

    .line 52
    goto :goto_0

    .line 53
    :cond_0
    iget-object v0, p0, Landroidx/paging/m2;->a:Ljava/util/List;

    .line 55
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 58
    move-result-object v0

    .line 59
    move-object v2, v0

    .line 60
    check-cast v2, Landroidx/paging/h5;

    .line 62
    iget v0, p0, Landroidx/paging/m2;->c:I

    .line 64
    sub-int v4, p1, v0

    .line 66
    invoke-virtual {p0}, Landroidx/paging/m2;->m()I

    .line 69
    move-result v0

    .line 70
    sub-int/2addr v0, p1

    .line 71
    iget p1, p0, Landroidx/paging/m2;->d:I

    .line 73
    sub-int/2addr v0, p1

    .line 74
    add-int/lit8 v5, v0, -0x1

    .line 76
    invoke-direct {p0}, Landroidx/paging/m2;->k()I

    .line 79
    move-result v6

    .line 80
    invoke-direct {p0}, Landroidx/paging/m2;->l()I

    .line 83
    move-result v7

    .line 84
    invoke-virtual/range {v2 .. v7}, Landroidx/paging/h5;->k(IIIII)Landroidx/paging/k5$a;

    .line 87
    move-result-object p1

    .line 88
    return-object p1
.end method

.method public getItem(I)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TT;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/m2;->a:Ljava/util/List;

    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    :goto_0
    if-ge v1, v0, :cond_1

    .line 10
    iget-object v2, p0, Landroidx/paging/m2;->a:Ljava/util/List;

    .line 12
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 15
    move-result-object v2

    .line 16
    check-cast v2, Landroidx/paging/h5;

    .line 18
    invoke-virtual {v2}, Landroidx/paging/h5;->g()Ljava/util/List;

    .line 21
    move-result-object v2

    .line 22
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 25
    move-result v2

    .line 26
    if-le v2, p1, :cond_0

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    sub-int/2addr p1, v2

    .line 30
    add-int/lit8 v1, v1, 0x1

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    :goto_1
    iget-object v0, p0, Landroidx/paging/m2;->a:Ljava/util/List;

    .line 35
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 38
    move-result-object v0

    .line 39
    check-cast v0, Landroidx/paging/h5;

    .line 41
    invoke-virtual {v0}, Landroidx/paging/h5;->g()Ljava/util/List;

    .line 44
    move-result-object v0

    .line 45
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 48
    move-result-object p1

    .line 49
    return-object p1
.end method

.method public hashCode()I
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/paging/m2;->k()I

    .line 4
    move-result v0

    .line 5
    mul-int/lit8 v0, v0, 0x1f

    .line 7
    invoke-direct {p0}, Landroidx/paging/m2;->l()I

    .line 10
    move-result v1

    .line 11
    mul-int/lit8 v1, v1, 0x1f

    .line 13
    add-int/2addr v1, v0

    .line 14
    iget v0, p0, Landroidx/paging/m2;->c:I

    .line 16
    mul-int/lit8 v0, v0, 0x1f

    .line 18
    add-int/2addr v0, v1

    .line 19
    iget v1, p0, Landroidx/paging/m2;->d:I

    .line 21
    mul-int/lit8 v1, v1, 0x1f

    .line 23
    add-int/2addr v1, v0

    .line 24
    iget-object v0, p0, Landroidx/paging/m2;->a:Ljava/util/List;

    .line 26
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 29
    move-result v0

    .line 30
    mul-int/lit8 v0, v0, 0x1f

    .line 32
    add-int/2addr v0, v1

    .line 33
    return v0
.end method

.method public final j(I)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TT;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/paging/m2;->d(I)V

    .line 4
    iget v0, p0, Landroidx/paging/m2;->c:I

    .line 6
    sub-int/2addr p1, v0

    .line 7
    if-ltz p1, :cond_1

    .line 9
    iget v0, p0, Landroidx/paging/m2;->b:I

    .line 11
    if-lt p1, v0, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-virtual {p0, p1}, Landroidx/paging/m2;->getItem(I)Ljava/lang/Object;

    .line 17
    move-result-object p1

    .line 18
    return-object p1

    .line 19
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 20
    return-object p1
.end method

.method public m()I
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/paging/m2;->c:I

    .line 3
    iget v1, p0, Landroidx/paging/m2;->b:I

    .line 5
    add-int/2addr v0, v1

    .line 6
    iget v1, p0, Landroidx/paging/m2;->d:I

    .line 8
    add-int/2addr v0, v1

    .line 9
    return v0
.end method

.method public final n()Landroidx/paging/k5$b;
    .locals 7
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/paging/m2;->b:I

    .line 3
    new-instance v1, Landroidx/paging/k5$b;

    .line 5
    div-int/lit8 v2, v0, 0x2

    .line 7
    invoke-direct {p0}, Landroidx/paging/m2;->k()I

    .line 10
    move-result v4

    .line 11
    invoke-direct {p0}, Landroidx/paging/m2;->l()I

    .line 14
    move-result v5

    .line 15
    const/4 v6, 0x0

    .line 16
    move v3, v2

    .line 17
    invoke-direct/range {v1 .. v6}, Landroidx/paging/k5;-><init>(IIIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 20
    return-object v1
.end method

.method public final p(Landroidx/paging/b2;)Landroidx/paging/m3;
    .locals 1
    .param p1    # Landroidx/paging/b2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/b2<",
            "TT;>;)",
            "Landroidx/paging/m3<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "pageEvent"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    instance-of v0, p1, Landroidx/paging/b2$b;

    .line 8
    if-eqz v0, :cond_0

    .line 10
    check-cast p1, Landroidx/paging/b2$b;

    .line 12
    invoke-direct {p0, p1}, Landroidx/paging/m2;->o(Landroidx/paging/b2$b;)Landroidx/paging/m3;

    .line 15
    move-result-object p1

    .line 16
    return-object p1

    .line 17
    :cond_0
    instance-of v0, p1, Landroidx/paging/b2$a;

    .line 19
    if-eqz v0, :cond_1

    .line 21
    check-cast p1, Landroidx/paging/b2$a;

    .line 23
    invoke-direct {p0, p1}, Landroidx/paging/m2;->g(Landroidx/paging/b2$a;)Landroidx/paging/m3;

    .line 26
    move-result-object p1

    .line 27
    return-object p1

    .line 28
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 30
    const-string v0, "Paging received an event to process StaticList or LoadStateUpdate while\nprocessing Inserts and Drops. If you see this exception, it is most\nlikely a bug in the library. Please file a bug so we can fix it at:\nhttps://issuetracker.google.com/issues/new?component=413106"

    .line 32
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 35
    throw p1
.end method

.method public final q()Landroidx/paging/c1;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/paging/c1<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/paging/m2;->c:I

    .line 3
    iget v1, p0, Landroidx/paging/m2;->d:I

    .line 5
    iget-object v2, p0, Landroidx/paging/m2;->a:Ljava/util/List;

    .line 7
    check-cast v2, Ljava/lang/Iterable;

    .line 9
    new-instance v3, Ljava/util/ArrayList;

    .line 11
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 14
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 17
    move-result-object v2

    .line 18
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    move-result v4

    .line 22
    if-eqz v4, :cond_0

    .line 24
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    move-result-object v4

    .line 28
    check-cast v4, Landroidx/paging/h5;

    .line 30
    invoke-virtual {v4}, Landroidx/paging/h5;->g()Ljava/util/List;

    .line 33
    move-result-object v4

    .line 34
    check-cast v4, Ljava/lang/Iterable;

    .line 36
    invoke-static {v3, v4}, Lkotlin/collections/CollectionsKt;->s0(Ljava/util/Collection;Ljava/lang/Iterable;)Z

    .line 39
    goto :goto_0

    .line 40
    :cond_0
    new-instance v2, Landroidx/paging/c1;

    .line 42
    invoke-direct {v2, v0, v1, v3}, Landroidx/paging/c1;-><init>(IILjava/util/List;)V

    .line 45
    return-object v2
.end method

.method public toString()Ljava/lang/String;
    .locals 10
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/paging/m2;->b:I

    .line 3
    new-instance v1, Ljava/util/ArrayList;

    .line 5
    invoke-direct {v1, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 8
    const/4 v2, 0x0

    .line 9
    :goto_0
    if-ge v2, v0, :cond_0

    .line 11
    invoke-virtual {p0, v2}, Landroidx/paging/m2;->getItem(I)Ljava/lang/Object;

    .line 14
    move-result-object v3

    .line 15
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 18
    add-int/lit8 v2, v2, 0x1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/16 v8, 0x3f

    .line 23
    const/4 v9, 0x0

    .line 24
    const/4 v2, 0x0

    .line 25
    const/4 v3, 0x0

    .line 26
    const/4 v4, 0x0

    .line 27
    const/4 v5, 0x0

    .line 28
    const/4 v6, 0x0

    .line 29
    const/4 v7, 0x0

    .line 30
    invoke-static/range {v1 .. v9}, Lkotlin/collections/CollectionsKt;->r3(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    .line 33
    move-result-object v0

    .line 34
    new-instance v1, Ljava/lang/StringBuilder;

    .line 36
    const-string v2, "[("

    .line 38
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 41
    iget v2, p0, Landroidx/paging/m2;->c:I

    .line 43
    const-string v3, " placeholders), "

    .line 45
    const-string v4, ", ("

    .line 47
    invoke-static {v1, v2, v3, v0, v4}, Landroidx/paging/l2;->a(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 50
    iget v0, p0, Landroidx/paging/m2;->d:I

    .line 52
    const-string v2, " placeholders)]"

    .line 54
    invoke-static {v1, v0, v2}, Landroid/support/v4/media/b;->a(Ljava/lang/StringBuilder;ILjava/lang/String;)Ljava/lang/String;

    .line 57
    move-result-object v0

    .line 58
    return-object v0
.end method
