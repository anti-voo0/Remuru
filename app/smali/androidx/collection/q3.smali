.class public Landroidx/collection/q3;
.super Ljava/lang/Object;
.source "SparseArrayCompat.jvm.kt"

# interfaces
.implements Ljava/lang/Cloneable;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Ljava/lang/Cloneable;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSparseArrayCompat.jvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SparseArrayCompat.jvm.kt\nandroidx/collection/SparseArrayCompat\n+ 2 SparseArrayCompat.kt\nandroidx/collection/SparseArrayCompatKt\n+ 3 CollectionPlatformUtils.jvm.kt\nandroidx/collection/CollectionPlatformUtils\n*L\n1#1,263:1\n250#2,9:264\n263#2,5:273\n271#2,5:278\n279#2,7:283\n294#2,9:290\n327#2,30:299\n360#2,2:329\n327#2,37:331\n367#2,3:368\n327#2,30:371\n371#2:401\n376#2,4:402\n383#2:406\n387#2,4:407\n395#2,5:411\n401#2:417\n406#2,5:418\n414#2,4:423\n422#2,9:427\n435#2:436\n440#2:437\n422#2,9:438\n445#2,8:447\n456#2,17:455\n476#2,21:472\n24#3:416\n*S KotlinDebug\n*F\n+ 1 SparseArrayCompat.jvm.kt\nandroidx/collection/SparseArrayCompat\n*L\n123#1:264,9\n126#1:273,5\n135#1:278,5\n144#1:283,7\n155#1:290,9\n161#1:299,30\n168#1:329,2\n168#1:331,37\n179#1:368,3\n179#1:371,30\n179#1:401\n182#1:402,4\n198#1:406\n204#1:407,4\n210#1:411,5\n210#1:417\n216#1:418,5\n226#1:423,4\n238#1:427,9\n241#1:436\n244#1:437\n244#1:438,9\n247#1:447,8\n253#1:455,17\n261#1:472,21\n210#1:416\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001a\n\u0002\u0010\u0008\n\u0002\u0008\u000b\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008$\n\u0002\u0010\u000e\n\u0002\u0008\u0004\n\u0002\u0010\u0015\n\u0002\u0008\u0002\n\u0002\u0010\u0011\n\u0002\u0008\u0006\u0008\u0016\u0018\u0000*\u0004\u0008\u0000\u0010\u00012\u00020\u0002B\u0013\u0008\u0007\u0012\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0015\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0000H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u001a\u0010\n\u001a\u0004\u0018\u00018\u00002\u0006\u0010\t\u001a\u00020\u0003H\u0096\u0002\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u001f\u0010\r\u001a\u00028\u00002\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u000c\u001a\u00028\u0000H\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\u0003H\u0017\u00a2\u0006\u0004\u0008\u0010\u0010\u0006J\u0017\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\u0003H\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0006J!\u0010\u0015\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\u00032\u0008\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0003H\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0006J\u001f\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0003H\u0016\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ!\u0010\u001c\u001a\u0004\u0018\u00018\u00002\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00028\u0000H\u0016\u00a2\u0006\u0004\u0008\u001c\u0010\u000eJ\'\u0010\u001f\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00028\u00002\u0006\u0010\u001e\u001a\u00028\u0000H\u0016\u00a2\u0006\u0004\u0008\u001f\u0010 J\u001f\u0010!\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00028\u0000H\u0016\u00a2\u0006\u0004\u0008!\u0010\"J\u001f\u0010$\u001a\u00020\u000f2\u000e\u0010#\u001a\n\u0012\u0006\u0008\u0001\u0012\u00028\u00000\u0000H\u0016\u00a2\u0006\u0004\u0008$\u0010%J!\u0010&\u001a\u0004\u0018\u00018\u00002\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00028\u0000H\u0016\u00a2\u0006\u0004\u0008&\u0010\u000eJ\u000f\u0010\'\u001a\u00020\u0003H\u0016\u00a2\u0006\u0004\u0008\'\u0010(J\u000f\u0010)\u001a\u00020\u0014H\u0016\u00a2\u0006\u0004\u0008)\u0010*J\u0017\u0010+\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0003H\u0016\u00a2\u0006\u0004\u0008+\u0010,J\u0017\u0010-\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00020\u0003H\u0016\u00a2\u0006\u0004\u0008-\u0010\u000bJ\u001f\u0010.\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00028\u0000H\u0016\u00a2\u0006\u0004\u0008.\u0010\"J\u0017\u0010/\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0003H\u0016\u00a2\u0006\u0004\u0008/\u0010,J\u0017\u00100\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00028\u0000H\u0016\u00a2\u0006\u0004\u00080\u00101J\u0017\u00102\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\u0003H\u0016\u00a2\u0006\u0004\u00082\u00103J\u0017\u00104\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00028\u0000H\u0016\u00a2\u0006\u0004\u00084\u00105J\u000f\u00106\u001a\u00020\u000fH\u0016\u00a2\u0006\u0004\u00086\u00107J\u001f\u00108\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00028\u0000H\u0016\u00a2\u0006\u0004\u00088\u0010\"J\u000f\u0010:\u001a\u000209H\u0016\u00a2\u0006\u0004\u0008:\u0010;R\u0016\u0010=\u001a\u00020\u00148\u0000@\u0000X\u0081\u000e\u00a2\u0006\u0006\n\u0004\u00088\u0010<R\u0016\u0010@\u001a\u00020>8\u0000@\u0000X\u0081\u000e\u00a2\u0006\u0006\n\u0004\u00086\u0010?R\u001e\u0010C\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120A8\u0000@\u0000X\u0081\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010BR\u0016\u0010\u0019\u001a\u00020\u00038\u0000@\u0000X\u0081\u000e\u00a2\u0006\u0006\n\u0004\u00082\u0010DR\u0011\u0010F\u001a\u00020\u00148G\u00a2\u0006\u0006\u001a\u0004\u0008E\u0010*\u00a8\u0006G"
    }
    d2 = {
        "Landroidx/collection/q3;",
        "E",
        "",
        "",
        "initialCapacity",
        "<init>",
        "(I)V",
        "c",
        "()Landroidx/collection/q3;",
        "key",
        "g",
        "(I)Ljava/lang/Object;",
        "defaultValue",
        "h",
        "(ILjava/lang/Object;)Ljava/lang/Object;",
        "",
        "f",
        "q",
        "",
        "value",
        "",
        "r",
        "(ILjava/lang/Object;)Z",
        "index",
        "s",
        "size",
        "t",
        "(II)V",
        "u",
        "oldValue",
        "newValue",
        "v",
        "(ILjava/lang/Object;Ljava/lang/Object;)Z",
        "n",
        "(ILjava/lang/Object;)V",
        "other",
        "o",
        "(Landroidx/collection/q3;)V",
        "p",
        "x",
        "()I",
        "l",
        "()Z",
        "m",
        "(I)I",
        "y",
        "w",
        "j",
        "k",
        "(Ljava/lang/Object;)I",
        "d",
        "(I)Z",
        "e",
        "(Ljava/lang/Object;)Z",
        "b",
        "()V",
        "a",
        "",
        "toString",
        "()Ljava/lang/String;",
        "Z",
        "garbage",
        "",
        "[I",
        "keys",
        "",
        "[Ljava/lang/Object;",
        "values",
        "I",
        "i",
        "isEmpty",
        "collection"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nSparseArrayCompat.jvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SparseArrayCompat.jvm.kt\nandroidx/collection/SparseArrayCompat\n+ 2 SparseArrayCompat.kt\nandroidx/collection/SparseArrayCompatKt\n+ 3 CollectionPlatformUtils.jvm.kt\nandroidx/collection/CollectionPlatformUtils\n*L\n1#1,263:1\n250#2,9:264\n263#2,5:273\n271#2,5:278\n279#2,7:283\n294#2,9:290\n327#2,30:299\n360#2,2:329\n327#2,37:331\n367#2,3:368\n327#2,30:371\n371#2:401\n376#2,4:402\n383#2:406\n387#2,4:407\n395#2,5:411\n401#2:417\n406#2,5:418\n414#2,4:423\n422#2,9:427\n435#2:436\n440#2:437\n422#2,9:438\n445#2,8:447\n456#2,17:455\n476#2,21:472\n24#3:416\n*S KotlinDebug\n*F\n+ 1 SparseArrayCompat.jvm.kt\nandroidx/collection/SparseArrayCompat\n*L\n123#1:264,9\n126#1:273,5\n135#1:278,5\n144#1:283,7\n155#1:290,9\n161#1:299,30\n168#1:329,2\n168#1:331,37\n179#1:368,3\n179#1:371,30\n179#1:401\n182#1:402,4\n198#1:406\n204#1:407,4\n210#1:411,5\n210#1:417\n216#1:418,5\n226#1:423,4\n238#1:427,9\n241#1:436\n244#1:437\n244#1:438,9\n247#1:447,8\n253#1:455,17\n261#1:472,21\n210#1:416\n*E\n"
    }
.end annotation


# instance fields
.field public synthetic a:Z
    .annotation build Lkotlin/jvm/JvmField;
    .end annotation
.end field

.field public synthetic b:[I
    .annotation build Lkotlin/jvm/JvmField;
    .end annotation
.end field

.field public synthetic c:[Ljava/lang/Object;
    .annotation build Lkotlin/jvm/JvmField;
    .end annotation
.end field

.field public synthetic d:I
    .annotation build Lkotlin/jvm/JvmField;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 3
    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-direct {p0, v2, v0, v1}, Landroidx/collection/q3;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 1
    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-nez p1, :cond_0

    .line 3
    sget-object p1, Lr/a;->a:[I

    iput-object p1, p0, Landroidx/collection/q3;->b:[I

    .line 4
    sget-object p1, Lr/a;->c:[Ljava/lang/Object;

    iput-object p1, p0, Landroidx/collection/q3;->c:[Ljava/lang/Object;

    return-void

    .line 5
    :cond_0
    invoke-static {p1}, Lr/a;->e(I)I

    move-result p1

    .line 6
    new-array v0, p1, [I

    iput-object v0, p0, Landroidx/collection/q3;->b:[I

    .line 7
    new-array p1, p1, [Ljava/lang/Object;

    iput-object p1, p0, Landroidx/collection/q3;->c:[Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    const/16 p1, 0xa

    .line 8
    :cond_0
    invoke-direct {p0, p1}, Landroidx/collection/q3;-><init>(I)V

    return-void
.end method


# virtual methods
.method public a(ILjava/lang/Object;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ITE;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/collection/q3;->d:I

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v1, p0, Landroidx/collection/q3;->b:[I

    .line 7
    add-int/lit8 v2, v0, -0x1

    .line 9
    aget v1, v1, v2

    .line 11
    if-gt p1, v1, :cond_0

    .line 13
    invoke-virtual {p0, p1, p2}, Landroidx/collection/q3;->n(ILjava/lang/Object;)V

    .line 16
    return-void

    .line 17
    :cond_0
    iget-boolean v1, p0, Landroidx/collection/q3;->a:Z

    .line 19
    if-eqz v1, :cond_1

    .line 21
    iget-object v1, p0, Landroidx/collection/q3;->b:[I

    .line 23
    array-length v1, v1

    .line 24
    if-lt v0, v1, :cond_1

    .line 26
    invoke-static {p0}, Landroidx/collection/r3;->a(Landroidx/collection/q3;)V

    .line 29
    :cond_1
    iget v0, p0, Landroidx/collection/q3;->d:I

    .line 31
    iget-object v1, p0, Landroidx/collection/q3;->b:[I

    .line 33
    array-length v1, v1

    .line 34
    if-lt v0, v1, :cond_2

    .line 36
    add-int/lit8 v1, v0, 0x1

    .line 38
    invoke-static {v1}, Lr/a;->e(I)I

    .line 41
    move-result v1

    .line 42
    iget-object v2, p0, Landroidx/collection/q3;->b:[I

    .line 44
    invoke-static {v2, v1}, Ljava/util/Arrays;->copyOf([II)[I

    .line 47
    move-result-object v2

    .line 48
    const-string v3, "copyOf(...)"

    .line 50
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 53
    iput-object v2, p0, Landroidx/collection/q3;->b:[I

    .line 55
    iget-object v2, p0, Landroidx/collection/q3;->c:[Ljava/lang/Object;

    .line 57
    invoke-static {v2, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 60
    move-result-object v1

    .line 61
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 64
    iput-object v1, p0, Landroidx/collection/q3;->c:[Ljava/lang/Object;

    .line 66
    :cond_2
    iget-object v1, p0, Landroidx/collection/q3;->b:[I

    .line 68
    aput p1, v1, v0

    .line 70
    iget-object p1, p0, Landroidx/collection/q3;->c:[Ljava/lang/Object;

    .line 72
    aput-object p2, p1, v0

    .line 74
    add-int/lit8 v0, v0, 0x1

    .line 76
    iput v0, p0, Landroidx/collection/q3;->d:I

    .line 78
    return-void
.end method

.method public b()V
    .locals 5

    .prologue
    .line 1
    iget v0, p0, Landroidx/collection/q3;->d:I

    .line 3
    iget-object v1, p0, Landroidx/collection/q3;->c:[Ljava/lang/Object;

    .line 5
    const/4 v2, 0x0

    .line 6
    move v3, v2

    .line 7
    :goto_0
    if-ge v3, v0, :cond_0

    .line 9
    const/4 v4, 0x0

    .line 10
    aput-object v4, v1, v3

    .line 12
    add-int/lit8 v3, v3, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iput v2, p0, Landroidx/collection/q3;->d:I

    .line 17
    iput-boolean v2, p0, Landroidx/collection/q3;->a:Z

    .line 19
    return-void
.end method

.method public c()Landroidx/collection/q3;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/collection/q3<",
            "TE;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    move-result-object v0

    .line 5
    const-string v1, "null cannot be cast to non-null type androidx.collection.SparseArrayCompat<E of androidx.collection.SparseArrayCompat>"

    .line 7
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    check-cast v0, Landroidx/collection/q3;

    .line 12
    iget-object v1, p0, Landroidx/collection/q3;->b:[I

    .line 14
    invoke-virtual {v1}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 17
    move-result-object v1

    .line 18
    check-cast v1, [I

    .line 20
    iput-object v1, v0, Landroidx/collection/q3;->b:[I

    .line 22
    iget-object v1, p0, Landroidx/collection/q3;->c:[Ljava/lang/Object;

    .line 24
    invoke-virtual {v1}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 27
    move-result-object v1

    .line 28
    check-cast v1, [Ljava/lang/Object;

    .line 30
    iput-object v1, v0, Landroidx/collection/q3;->c:[Ljava/lang/Object;

    .line 32
    return-object v0
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/collection/q3;->c()Landroidx/collection/q3;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public d(I)Z
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/collection/q3;->j(I)I

    .line 4
    move-result p1

    .line 5
    if-ltz p1, :cond_0

    .line 7
    const/4 p1, 0x1

    .line 8
    return p1

    .line 9
    :cond_0
    const/4 p1, 0x0

    .line 10
    return p1
.end method

.method public e(Ljava/lang/Object;)Z
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;)Z"
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/collection/q3;->a:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-static {p0}, Landroidx/collection/r3;->a(Landroidx/collection/q3;)V

    .line 8
    :cond_0
    iget v0, p0, Landroidx/collection/q3;->d:I

    .line 10
    const/4 v1, 0x0

    .line 11
    move v2, v1

    .line 12
    :goto_0
    if-ge v2, v0, :cond_2

    .line 14
    iget-object v3, p0, Landroidx/collection/q3;->c:[Ljava/lang/Object;

    .line 16
    aget-object v3, v3, v2

    .line 18
    if-ne v3, p1, :cond_1

    .line 20
    goto :goto_1

    .line 21
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 23
    goto :goto_0

    .line 24
    :cond_2
    const/4 v2, -0x1

    .line 25
    :goto_1
    if-ltz v2, :cond_3

    .line 27
    const/4 p1, 0x1

    .line 28
    return p1

    .line 29
    :cond_3
    return v1
.end method

.method public f(I)V
    .locals 0
    .annotation runtime Lkotlin/Deprecated;
        message = "Alias for remove(int)."
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "remove(key)"
            imports = {}
        .end subannotation
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/collection/q3;->q(I)V

    .line 4
    return-void
.end method

.method public g(I)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TE;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/collection/r3;->g(Landroidx/collection/q3;I)Ljava/lang/Object;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public h(ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ITE;)TE;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/collection/r3;->h(Landroidx/collection/q3;ILjava/lang/Object;)Ljava/lang/Object;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final i()Z
    .locals 1
    .annotation build Lkotlin/jvm/JvmName;
        name = "getIsEmpty"
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/collection/q3;->l()Z

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public j(I)I
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/collection/q3;->a:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-static {p0}, Landroidx/collection/r3;->a(Landroidx/collection/q3;)V

    .line 8
    :cond_0
    iget-object v0, p0, Landroidx/collection/q3;->b:[I

    .line 10
    iget v1, p0, Landroidx/collection/q3;->d:I

    .line 12
    invoke-static {v0, v1, p1}, Lr/a;->a([III)I

    .line 15
    move-result p1

    .line 16
    return p1
.end method

.method public k(Ljava/lang/Object;)I
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;)I"
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/collection/q3;->a:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-static {p0}, Landroidx/collection/r3;->a(Landroidx/collection/q3;)V

    .line 8
    :cond_0
    iget v0, p0, Landroidx/collection/q3;->d:I

    .line 10
    const/4 v1, 0x0

    .line 11
    :goto_0
    if-ge v1, v0, :cond_2

    .line 13
    iget-object v2, p0, Landroidx/collection/q3;->c:[Ljava/lang/Object;

    .line 15
    aget-object v2, v2, v1

    .line 17
    if-ne v2, p1, :cond_1

    .line 19
    return v1

    .line 20
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 22
    goto :goto_0

    .line 23
    :cond_2
    const/4 p1, -0x1

    .line 24
    return p1
.end method

.method public l()Z
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/collection/q3;->x()I

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    const/4 v0, 0x1

    .line 8
    return v0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    return v0
.end method

.method public m(I)I
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/collection/q3;->a:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-static {p0}, Landroidx/collection/r3;->a(Landroidx/collection/q3;)V

    .line 8
    :cond_0
    iget-object v0, p0, Landroidx/collection/q3;->b:[I

    .line 10
    aget p1, v0, p1

    .line 12
    return p1
.end method

.method public n(ILjava/lang/Object;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ITE;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/collection/q3;->b:[I

    .line 3
    iget v1, p0, Landroidx/collection/q3;->d:I

    .line 5
    invoke-static {v0, v1, p1}, Lr/a;->a([III)I

    .line 8
    move-result v0

    .line 9
    if-ltz v0, :cond_0

    .line 11
    iget-object p1, p0, Landroidx/collection/q3;->c:[Ljava/lang/Object;

    .line 13
    aput-object p2, p1, v0

    .line 15
    return-void

    .line 16
    :cond_0
    not-int v0, v0

    .line 17
    iget v1, p0, Landroidx/collection/q3;->d:I

    .line 19
    if-ge v0, v1, :cond_1

    .line 21
    iget-object v1, p0, Landroidx/collection/q3;->c:[Ljava/lang/Object;

    .line 23
    aget-object v1, v1, v0

    .line 25
    invoke-static {}, Landroidx/collection/r3;->b()Ljava/lang/Object;

    .line 28
    move-result-object v2

    .line 29
    if-ne v1, v2, :cond_1

    .line 31
    iget-object v1, p0, Landroidx/collection/q3;->b:[I

    .line 33
    aput p1, v1, v0

    .line 35
    iget-object p1, p0, Landroidx/collection/q3;->c:[Ljava/lang/Object;

    .line 37
    aput-object p2, p1, v0

    .line 39
    return-void

    .line 40
    :cond_1
    iget-boolean v1, p0, Landroidx/collection/q3;->a:Z

    .line 42
    if-eqz v1, :cond_2

    .line 44
    iget v1, p0, Landroidx/collection/q3;->d:I

    .line 46
    iget-object v2, p0, Landroidx/collection/q3;->b:[I

    .line 48
    array-length v2, v2

    .line 49
    if-lt v1, v2, :cond_2

    .line 51
    invoke-static {p0}, Landroidx/collection/r3;->a(Landroidx/collection/q3;)V

    .line 54
    iget-object v0, p0, Landroidx/collection/q3;->b:[I

    .line 56
    iget v1, p0, Landroidx/collection/q3;->d:I

    .line 58
    invoke-static {v0, v1, p1}, Lr/a;->a([III)I

    .line 61
    move-result v0

    .line 62
    not-int v0, v0

    .line 63
    :cond_2
    iget v1, p0, Landroidx/collection/q3;->d:I

    .line 65
    iget-object v2, p0, Landroidx/collection/q3;->b:[I

    .line 67
    array-length v2, v2

    .line 68
    if-lt v1, v2, :cond_3

    .line 70
    add-int/lit8 v1, v1, 0x1

    .line 72
    invoke-static {v1}, Lr/a;->e(I)I

    .line 75
    move-result v1

    .line 76
    iget-object v2, p0, Landroidx/collection/q3;->b:[I

    .line 78
    invoke-static {v2, v1}, Ljava/util/Arrays;->copyOf([II)[I

    .line 81
    move-result-object v2

    .line 82
    const-string v3, "copyOf(...)"

    .line 84
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 87
    iput-object v2, p0, Landroidx/collection/q3;->b:[I

    .line 89
    iget-object v2, p0, Landroidx/collection/q3;->c:[Ljava/lang/Object;

    .line 91
    invoke-static {v2, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 94
    move-result-object v1

    .line 95
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 98
    iput-object v1, p0, Landroidx/collection/q3;->c:[Ljava/lang/Object;

    .line 100
    :cond_3
    iget v1, p0, Landroidx/collection/q3;->d:I

    .line 102
    sub-int v2, v1, v0

    .line 104
    if-eqz v2, :cond_4

    .line 106
    iget-object v2, p0, Landroidx/collection/q3;->b:[I

    .line 108
    add-int/lit8 v3, v0, 0x1

    .line 110
    invoke-static {v2, v2, v3, v0, v1}, Lkotlin/collections/ArraysKt;->z0([I[IIII)[I

    .line 113
    iget-object v1, p0, Landroidx/collection/q3;->c:[Ljava/lang/Object;

    .line 115
    iget v2, p0, Landroidx/collection/q3;->d:I

    .line 117
    invoke-static {v1, v1, v3, v0, v2}, Lkotlin/collections/ArraysKt;->B0([Ljava/lang/Object;[Ljava/lang/Object;III)[Ljava/lang/Object;

    .line 120
    :cond_4
    iget-object v1, p0, Landroidx/collection/q3;->b:[I

    .line 122
    aput p1, v1, v0

    .line 124
    iget-object p1, p0, Landroidx/collection/q3;->c:[Ljava/lang/Object;

    .line 126
    aput-object p2, p1, v0

    .line 128
    iget p1, p0, Landroidx/collection/q3;->d:I

    .line 130
    add-int/lit8 p1, p1, 0x1

    .line 132
    iput p1, p0, Landroidx/collection/q3;->d:I

    .line 134
    return-void
.end method

.method public o(Landroidx/collection/q3;)V
    .locals 8
    .param p1    # Landroidx/collection/q3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/collection/q3<",
            "+TE;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "other"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p1}, Landroidx/collection/q3;->x()I

    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x0

    .line 11
    :goto_0
    if-ge v1, v0, :cond_5

    .line 13
    invoke-virtual {p1, v1}, Landroidx/collection/q3;->m(I)I

    .line 16
    move-result v2

    .line 17
    invoke-virtual {p1, v1}, Landroidx/collection/q3;->y(I)Ljava/lang/Object;

    .line 20
    move-result-object v3

    .line 21
    iget-object v4, p0, Landroidx/collection/q3;->b:[I

    .line 23
    iget v5, p0, Landroidx/collection/q3;->d:I

    .line 25
    invoke-static {v4, v5, v2}, Lr/a;->a([III)I

    .line 28
    move-result v4

    .line 29
    if-ltz v4, :cond_0

    .line 31
    iget-object v2, p0, Landroidx/collection/q3;->c:[Ljava/lang/Object;

    .line 33
    aput-object v3, v2, v4

    .line 35
    goto/16 :goto_1

    .line 37
    :cond_0
    not-int v4, v4

    .line 38
    iget v5, p0, Landroidx/collection/q3;->d:I

    .line 40
    if-ge v4, v5, :cond_1

    .line 42
    iget-object v5, p0, Landroidx/collection/q3;->c:[Ljava/lang/Object;

    .line 44
    aget-object v5, v5, v4

    .line 46
    invoke-static {}, Landroidx/collection/r3;->b()Ljava/lang/Object;

    .line 49
    move-result-object v6

    .line 50
    if-ne v5, v6, :cond_1

    .line 52
    iget-object v5, p0, Landroidx/collection/q3;->b:[I

    .line 54
    aput v2, v5, v4

    .line 56
    iget-object v2, p0, Landroidx/collection/q3;->c:[Ljava/lang/Object;

    .line 58
    aput-object v3, v2, v4

    .line 60
    goto :goto_1

    .line 61
    :cond_1
    iget-boolean v5, p0, Landroidx/collection/q3;->a:Z

    .line 63
    if-eqz v5, :cond_2

    .line 65
    iget v5, p0, Landroidx/collection/q3;->d:I

    .line 67
    iget-object v6, p0, Landroidx/collection/q3;->b:[I

    .line 69
    array-length v6, v6

    .line 70
    if-lt v5, v6, :cond_2

    .line 72
    invoke-static {p0}, Landroidx/collection/r3;->a(Landroidx/collection/q3;)V

    .line 75
    iget-object v4, p0, Landroidx/collection/q3;->b:[I

    .line 77
    iget v5, p0, Landroidx/collection/q3;->d:I

    .line 79
    invoke-static {v4, v5, v2}, Lr/a;->a([III)I

    .line 82
    move-result v4

    .line 83
    not-int v4, v4

    .line 84
    :cond_2
    iget v5, p0, Landroidx/collection/q3;->d:I

    .line 86
    iget-object v6, p0, Landroidx/collection/q3;->b:[I

    .line 88
    array-length v6, v6

    .line 89
    if-lt v5, v6, :cond_3

    .line 91
    add-int/lit8 v5, v5, 0x1

    .line 93
    invoke-static {v5}, Lr/a;->e(I)I

    .line 96
    move-result v5

    .line 97
    iget-object v6, p0, Landroidx/collection/q3;->b:[I

    .line 99
    invoke-static {v6, v5}, Ljava/util/Arrays;->copyOf([II)[I

    .line 102
    move-result-object v6

    .line 103
    const-string v7, "copyOf(...)"

    .line 105
    invoke-static {v6, v7}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 108
    iput-object v6, p0, Landroidx/collection/q3;->b:[I

    .line 110
    iget-object v6, p0, Landroidx/collection/q3;->c:[Ljava/lang/Object;

    .line 112
    invoke-static {v6, v5}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 115
    move-result-object v5

    .line 116
    invoke-static {v5, v7}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 119
    iput-object v5, p0, Landroidx/collection/q3;->c:[Ljava/lang/Object;

    .line 121
    :cond_3
    iget v5, p0, Landroidx/collection/q3;->d:I

    .line 123
    sub-int v6, v5, v4

    .line 125
    if-eqz v6, :cond_4

    .line 127
    iget-object v6, p0, Landroidx/collection/q3;->b:[I

    .line 129
    add-int/lit8 v7, v4, 0x1

    .line 131
    invoke-static {v6, v6, v7, v4, v5}, Lkotlin/collections/ArraysKt;->z0([I[IIII)[I

    .line 134
    iget-object v5, p0, Landroidx/collection/q3;->c:[Ljava/lang/Object;

    .line 136
    iget v6, p0, Landroidx/collection/q3;->d:I

    .line 138
    invoke-static {v5, v5, v7, v4, v6}, Lkotlin/collections/ArraysKt;->B0([Ljava/lang/Object;[Ljava/lang/Object;III)[Ljava/lang/Object;

    .line 141
    :cond_4
    iget-object v5, p0, Landroidx/collection/q3;->b:[I

    .line 143
    aput v2, v5, v4

    .line 145
    iget-object v2, p0, Landroidx/collection/q3;->c:[Ljava/lang/Object;

    .line 147
    aput-object v3, v2, v4

    .line 149
    iget v2, p0, Landroidx/collection/q3;->d:I

    .line 151
    add-int/lit8 v2, v2, 0x1

    .line 153
    iput v2, p0, Landroidx/collection/q3;->d:I

    .line 155
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 157
    goto/16 :goto_0

    .line 159
    :cond_5
    return-void
.end method

.method public p(ILjava/lang/Object;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ITE;)TE;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/collection/r3;->g(Landroidx/collection/q3;I)Ljava/lang/Object;

    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_5

    .line 7
    iget-object v1, p0, Landroidx/collection/q3;->b:[I

    .line 9
    iget v2, p0, Landroidx/collection/q3;->d:I

    .line 11
    invoke-static {v1, v2, p1}, Lr/a;->a([III)I

    .line 14
    move-result v1

    .line 15
    if-ltz v1, :cond_0

    .line 17
    iget-object p1, p0, Landroidx/collection/q3;->c:[Ljava/lang/Object;

    .line 19
    aput-object p2, p1, v1

    .line 21
    return-object v0

    .line 22
    :cond_0
    not-int v1, v1

    .line 23
    iget v2, p0, Landroidx/collection/q3;->d:I

    .line 25
    if-ge v1, v2, :cond_1

    .line 27
    iget-object v2, p0, Landroidx/collection/q3;->c:[Ljava/lang/Object;

    .line 29
    aget-object v2, v2, v1

    .line 31
    invoke-static {}, Landroidx/collection/r3;->b()Ljava/lang/Object;

    .line 34
    move-result-object v3

    .line 35
    if-ne v2, v3, :cond_1

    .line 37
    iget-object v2, p0, Landroidx/collection/q3;->b:[I

    .line 39
    aput p1, v2, v1

    .line 41
    iget-object p1, p0, Landroidx/collection/q3;->c:[Ljava/lang/Object;

    .line 43
    aput-object p2, p1, v1

    .line 45
    return-object v0

    .line 46
    :cond_1
    iget-boolean v2, p0, Landroidx/collection/q3;->a:Z

    .line 48
    if-eqz v2, :cond_2

    .line 50
    iget v2, p0, Landroidx/collection/q3;->d:I

    .line 52
    iget-object v3, p0, Landroidx/collection/q3;->b:[I

    .line 54
    array-length v3, v3

    .line 55
    if-lt v2, v3, :cond_2

    .line 57
    invoke-static {p0}, Landroidx/collection/r3;->a(Landroidx/collection/q3;)V

    .line 60
    iget-object v1, p0, Landroidx/collection/q3;->b:[I

    .line 62
    iget v2, p0, Landroidx/collection/q3;->d:I

    .line 64
    invoke-static {v1, v2, p1}, Lr/a;->a([III)I

    .line 67
    move-result v1

    .line 68
    not-int v1, v1

    .line 69
    :cond_2
    iget v2, p0, Landroidx/collection/q3;->d:I

    .line 71
    iget-object v3, p0, Landroidx/collection/q3;->b:[I

    .line 73
    array-length v3, v3

    .line 74
    if-lt v2, v3, :cond_3

    .line 76
    add-int/lit8 v2, v2, 0x1

    .line 78
    invoke-static {v2}, Lr/a;->e(I)I

    .line 81
    move-result v2

    .line 82
    iget-object v3, p0, Landroidx/collection/q3;->b:[I

    .line 84
    invoke-static {v3, v2}, Ljava/util/Arrays;->copyOf([II)[I

    .line 87
    move-result-object v3

    .line 88
    const-string v4, "copyOf(...)"

    .line 90
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 93
    iput-object v3, p0, Landroidx/collection/q3;->b:[I

    .line 95
    iget-object v3, p0, Landroidx/collection/q3;->c:[Ljava/lang/Object;

    .line 97
    invoke-static {v3, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 100
    move-result-object v2

    .line 101
    invoke-static {v2, v4}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 104
    iput-object v2, p0, Landroidx/collection/q3;->c:[Ljava/lang/Object;

    .line 106
    :cond_3
    iget v2, p0, Landroidx/collection/q3;->d:I

    .line 108
    sub-int v3, v2, v1

    .line 110
    if-eqz v3, :cond_4

    .line 112
    iget-object v3, p0, Landroidx/collection/q3;->b:[I

    .line 114
    add-int/lit8 v4, v1, 0x1

    .line 116
    invoke-static {v3, v3, v4, v1, v2}, Lkotlin/collections/ArraysKt;->z0([I[IIII)[I

    .line 119
    iget-object v2, p0, Landroidx/collection/q3;->c:[Ljava/lang/Object;

    .line 121
    iget v3, p0, Landroidx/collection/q3;->d:I

    .line 123
    invoke-static {v2, v2, v4, v1, v3}, Lkotlin/collections/ArraysKt;->B0([Ljava/lang/Object;[Ljava/lang/Object;III)[Ljava/lang/Object;

    .line 126
    :cond_4
    iget-object v2, p0, Landroidx/collection/q3;->b:[I

    .line 128
    aput p1, v2, v1

    .line 130
    iget-object p1, p0, Landroidx/collection/q3;->c:[Ljava/lang/Object;

    .line 132
    aput-object p2, p1, v1

    .line 134
    iget p1, p0, Landroidx/collection/q3;->d:I

    .line 136
    add-int/lit8 p1, p1, 0x1

    .line 138
    iput p1, p0, Landroidx/collection/q3;->d:I

    .line 140
    :cond_5
    return-object v0
.end method

.method public q(I)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/collection/r3;->p(Landroidx/collection/q3;I)V

    .line 4
    return-void
.end method

.method public r(ILjava/lang/Object;)Z
    .locals 1
    .param p2    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/collection/q3;->j(I)I

    .line 4
    move-result p1

    .line 5
    if-ltz p1, :cond_0

    .line 7
    invoke-virtual {p0, p1}, Landroidx/collection/q3;->y(I)Ljava/lang/Object;

    .line 10
    move-result-object v0

    .line 11
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    move-result p2

    .line 15
    if-eqz p2, :cond_0

    .line 17
    invoke-virtual {p0, p1}, Landroidx/collection/q3;->s(I)V

    .line 20
    const/4 p1, 0x1

    .line 21
    return p1

    .line 22
    :cond_0
    const/4 p1, 0x0

    .line 23
    return p1
.end method

.method public s(I)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/collection/q3;->c:[Ljava/lang/Object;

    .line 3
    aget-object v0, v0, p1

    .line 5
    invoke-static {}, Landroidx/collection/r3;->b()Ljava/lang/Object;

    .line 8
    move-result-object v1

    .line 9
    if-eq v0, v1, :cond_0

    .line 11
    iget-object v0, p0, Landroidx/collection/q3;->c:[Ljava/lang/Object;

    .line 13
    invoke-static {}, Landroidx/collection/r3;->b()Ljava/lang/Object;

    .line 16
    move-result-object v1

    .line 17
    aput-object v1, v0, p1

    .line 19
    const/4 p1, 0x1

    .line 20
    iput-boolean p1, p0, Landroidx/collection/q3;->a:Z

    .line 22
    :cond_0
    return-void
.end method

.method public t(II)V
    .locals 1

    .prologue
    .line 1
    add-int v0, p1, p2

    .line 3
    invoke-static {p2, v0}, Ljava/lang/Math;->min(II)I

    .line 6
    move-result p2

    .line 7
    :goto_0
    if-ge p1, p2, :cond_0

    .line 9
    invoke-virtual {p0, p1}, Landroidx/collection/q3;->s(I)V

    .line 12
    add-int/lit8 p1, p1, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 4
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/collection/q3;->x()I

    .line 4
    move-result v0

    .line 5
    if-gtz v0, :cond_0

    .line 7
    const-string v0, "{}"

    .line 9
    return-object v0

    .line 10
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 12
    iget v1, p0, Landroidx/collection/q3;->d:I

    .line 14
    mul-int/lit8 v1, v1, 0x1c

    .line 16
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 19
    const/16 v1, 0x7b

    .line 21
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 24
    iget v1, p0, Landroidx/collection/q3;->d:I

    .line 26
    const/4 v2, 0x0

    .line 27
    :goto_0
    if-ge v2, v1, :cond_3

    .line 29
    if-lez v2, :cond_1

    .line 31
    const-string v3, ", "

    .line 33
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    :cond_1
    invoke-virtual {p0, v2}, Landroidx/collection/q3;->m(I)I

    .line 39
    move-result v3

    .line 40
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 43
    const/16 v3, 0x3d

    .line 45
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 48
    invoke-virtual {p0, v2}, Landroidx/collection/q3;->y(I)Ljava/lang/Object;

    .line 51
    move-result-object v3

    .line 52
    if-eq v3, p0, :cond_2

    .line 54
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 57
    goto :goto_1

    .line 58
    :cond_2
    const-string v3, "(this Map)"

    .line 60
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 65
    goto :goto_0

    .line 66
    :cond_3
    const/16 v1, 0x7d

    .line 68
    const-string v2, "toString(...)"

    .line 70
    invoke-static {v0, v1, v2}, Landroidx/collection/c;->a(Ljava/lang/StringBuilder;CLjava/lang/String;)Ljava/lang/String;

    .line 73
    move-result-object v0

    .line 74
    return-object v0
.end method

.method public u(ILjava/lang/Object;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ITE;)TE;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/collection/q3;->j(I)I

    .line 4
    move-result p1

    .line 5
    if-ltz p1, :cond_0

    .line 7
    iget-object v0, p0, Landroidx/collection/q3;->c:[Ljava/lang/Object;

    .line 9
    aget-object v1, v0, p1

    .line 11
    aput-object p2, v0, p1

    .line 13
    return-object v1

    .line 14
    :cond_0
    const/4 p1, 0x0

    .line 15
    return-object p1
.end method

.method public v(ILjava/lang/Object;Ljava/lang/Object;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ITE;TE;)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/collection/q3;->j(I)I

    .line 4
    move-result p1

    .line 5
    if-ltz p1, :cond_0

    .line 7
    iget-object v0, p0, Landroidx/collection/q3;->c:[Ljava/lang/Object;

    .line 9
    aget-object v0, v0, p1

    .line 11
    invoke-static {v0, p2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    move-result p2

    .line 15
    if-eqz p2, :cond_0

    .line 17
    iget-object p2, p0, Landroidx/collection/q3;->c:[Ljava/lang/Object;

    .line 19
    aput-object p3, p2, p1

    .line 21
    const/4 p1, 0x1

    .line 22
    return p1

    .line 23
    :cond_0
    const/4 p1, 0x0

    .line 24
    return p1
.end method

.method public w(ILjava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ITE;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/collection/q3;->a:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-static {p0}, Landroidx/collection/r3;->a(Landroidx/collection/q3;)V

    .line 8
    :cond_0
    iget-object v0, p0, Landroidx/collection/q3;->c:[Ljava/lang/Object;

    .line 10
    aput-object p2, v0, p1

    .line 12
    return-void
.end method

.method public x()I
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/collection/q3;->a:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-static {p0}, Landroidx/collection/r3;->a(Landroidx/collection/q3;)V

    .line 8
    :cond_0
    iget v0, p0, Landroidx/collection/q3;->d:I

    .line 10
    return v0
.end method

.method public y(I)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TE;"
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/collection/q3;->a:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-static {p0}, Landroidx/collection/r3;->a(Landroidx/collection/q3;)V

    .line 8
    :cond_0
    iget-object v0, p0, Landroidx/collection/q3;->c:[Ljava/lang/Object;

    .line 10
    array-length v1, v0

    .line 11
    if-ge p1, v1, :cond_1

    .line 13
    aget-object p1, v0, p1

    .line 15
    return-object p1

    .line 16
    :cond_1
    new-instance p1, Ljava/lang/ArrayIndexOutOfBoundsException;

    .line 18
    invoke-direct {p1}, Ljava/lang/ArrayIndexOutOfBoundsException;-><init>()V

    .line 21
    throw p1
.end method
