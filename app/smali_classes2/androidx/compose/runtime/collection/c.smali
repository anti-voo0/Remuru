.class public final Landroidx/compose/runtime/collection/c;
.super Ljava/lang/Object;
.source "MultiValueMap.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<K:",
        "Ljava/lang/Object;",
        "V:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nMultiValueMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiValueMap.kt\nandroidx/compose/runtime/collection/MultiValueMap\n+ 2 ScatterMap.kt\nandroidx/collection/MutableScatterMap\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 ObjectList.kt\nandroidx/collection/ObjectListKt\n+ 5 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 6 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 7 ObjectList.kt\nandroidx/collection/ObjectList\n+ 8 ObjectList.kt\nandroidx/collection/MutableObjectList\n*L\n1#1,152:1\n694#2,5:153\n701#2,8:162\n1409#3,4:158\n1516#4:170\n372#5,3:171\n329#5,6:174\n339#5,3:181\n342#5,9:185\n375#5:194\n372#5,3:201\n329#5,6:204\n339#5,3:211\n342#5,2:215\n345#5,6:223\n375#5:229\n1399#6:180\n1270#6:184\n1399#6:210\n1270#6:214\n287#7,6:195\n287#7,6:217\n84#7:234\n943#8,4:230\n947#8,8:235\n*S KotlinDebug\n*F\n+ 1 MultiValueMap.kt\nandroidx/compose/runtime/collection/MultiValueMap\n*L\n44#1:153,5\n44#1:162,8\n45#1:158,4\n107#1:170\n108#1:171,3\n108#1:174,6\n108#1:181,3\n108#1:185,9\n108#1:194\n129#1:201,3\n129#1:204,6\n129#1:211,3\n129#1:215,2\n129#1:223,6\n129#1:229\n108#1:180\n108#1:184\n129#1:210\n129#1:214\n121#1:195,6\n132#1:217,6\n143#1:234\n143#1:230,4\n143#1:235,8\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0007\u0008\u0081@\u0018\u0000*\u0008\u0008\u0000\u0010\u0002*\u00020\u0001*\u0008\u0008\u0001\u0010\u0003*\u00020\u00012\u00020\u0001B\u001d\u0012\u0014\u0008\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0008\u001a\u00028\u00002\u0006\u0010\t\u001a\u00028\u0001\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\r\u0010\r\u001a\u00020\n\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0018\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0008\u001a\u00028\u0000H\u0086\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u001e\u0010\u0013\u001a\u0008\u0012\u0004\u0012\u00028\u00010\u00122\u0006\u0010\u0008\u001a\u00028\u0000H\u0086\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u000f\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u000f\u00a2\u0006\u0004\u0008\u0017\u0010\u0016J\u0017\u0010\u0018\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0008\u001a\u00028\u0000\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0008\u001a\u00028\u0000\u00a2\u0006\u0004\u0008\u001a\u0010\u0019J\u0013\u0010\u001b\u001a\u0008\u0012\u0004\u0012\u00028\u00010\u0012\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ;\u0010!\u001a\u00020\n2\u0006\u0010\u0008\u001a\u00028\u00002!\u0010 \u001a\u001d\u0012\u0013\u0012\u00118\u0001\u00a2\u0006\u000c\u0008\u001e\u0012\u0008\u0008\u001f\u0012\u0004\u0008\u0008(\t\u0012\u0004\u0012\u00020\n0\u001dH\u0086\u0008\u00a2\u0006\u0004\u0008!\u0010\"J3\u0010#\u001a\u00020\n2!\u0010 \u001a\u001d\u0012\u0013\u0012\u00118\u0001\u00a2\u0006\u000c\u0008\u001e\u0012\u0008\u0008\u001f\u0012\u0004\u0008\u0008(\t\u0012\u0004\u0012\u00020\n0\u001dH\u0086\u0008\u00a2\u0006\u0004\u0008#\u0010$J8\u0010&\u001a\u00020\n2\u0006\u0010\u0008\u001a\u00028\u00002!\u0010%\u001a\u001d\u0012\u0013\u0012\u00118\u0001\u00a2\u0006\u000c\u0008\u001e\u0012\u0008\u0008\u001f\u0012\u0004\u0008\u0008(\t\u0012\u0004\u0012\u00020\u000f0\u001d\u00a2\u0006\u0004\u0008&\u0010\"J\u0010\u0010(\u001a\u00020\'H\u00d6\u0001\u00a2\u0006\u0004\u0008(\u0010)J\u0010\u0010+\u001a\u00020*H\u00d6\u0001\u00a2\u0006\u0004\u0008+\u0010,J\u001a\u0010.\u001a\u00020\u000f2\u0008\u0010-\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003\u00a2\u0006\u0004\u0008.\u0010/R \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u00100\u0088\u0001\u0005\u0092\u0001\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0004\u00a8\u00061"
    }
    d2 = {
        "Landroidx/compose/runtime/collection/c;",
        "",
        "K",
        "V",
        "Landroidx/collection/r2;",
        "map",
        "d",
        "(Landroidx/collection/r2;)Landroidx/collection/r2;",
        "key",
        "value",
        "",
        "a",
        "(Landroidx/collection/r2;Ljava/lang/Object;Ljava/lang/Object;)V",
        "c",
        "(Landroidx/collection/r2;)V",
        "",
        "f",
        "(Landroidx/collection/r2;Ljava/lang/Object;)Z",
        "Landroidx/collection/z2;",
        "k",
        "(Landroidx/collection/r2;Ljava/lang/Object;)Landroidx/collection/z2;",
        "m",
        "(Landroidx/collection/r2;)Z",
        "n",
        "p",
        "(Landroidx/collection/r2;Ljava/lang/Object;)Ljava/lang/Object;",
        "o",
        "t",
        "(Landroidx/collection/r2;)Landroidx/collection/z2;",
        "Lkotlin/Function1;",
        "Lkotlin/ParameterName;",
        "name",
        "block",
        "i",
        "(Landroidx/collection/r2;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V",
        "j",
        "(Landroidx/collection/r2;Lkotlin/jvm/functions/Function1;)V",
        "condition",
        "q",
        "",
        "toString",
        "()Ljava/lang/String;",
        "",
        "hashCode",
        "()I",
        "other",
        "equals",
        "(Ljava/lang/Object;)Z",
        "Landroidx/collection/r2;",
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

.annotation runtime Lkotlin/jvm/JvmInline;
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nMultiValueMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiValueMap.kt\nandroidx/compose/runtime/collection/MultiValueMap\n+ 2 ScatterMap.kt\nandroidx/collection/MutableScatterMap\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 ObjectList.kt\nandroidx/collection/ObjectListKt\n+ 5 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 6 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 7 ObjectList.kt\nandroidx/collection/ObjectList\n+ 8 ObjectList.kt\nandroidx/collection/MutableObjectList\n*L\n1#1,152:1\n694#2,5:153\n701#2,8:162\n1409#3,4:158\n1516#4:170\n372#5,3:171\n329#5,6:174\n339#5,3:181\n342#5,9:185\n375#5:194\n372#5,3:201\n329#5,6:204\n339#5,3:211\n342#5,2:215\n345#5,6:223\n375#5:229\n1399#6:180\n1270#6:184\n1399#6:210\n1270#6:214\n287#7,6:195\n287#7,6:217\n84#7:234\n943#8,4:230\n947#8,8:235\n*S KotlinDebug\n*F\n+ 1 MultiValueMap.kt\nandroidx/compose/runtime/collection/MultiValueMap\n*L\n44#1:153,5\n44#1:162,8\n45#1:158,4\n107#1:170\n108#1:171,3\n108#1:174,6\n108#1:181,3\n108#1:185,9\n108#1:194\n129#1:201,3\n129#1:204,6\n129#1:211,3\n129#1:215,2\n129#1:223,6\n129#1:229\n108#1:180\n108#1:184\n129#1:210\n129#1:214\n121#1:195,6\n132#1:217,6\n143#1:234\n143#1:230,4\n143#1:235,8\n*E\n"
    }
.end annotation


# instance fields
.field private final a:Landroidx/collection/r2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/r2<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method private synthetic constructor <init>(Landroidx/collection/r2;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/runtime/collection/c;->a:Landroidx/collection/r2;

    .line 6
    return-void
.end method

.method public static final a(Landroidx/collection/r2;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 4
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/collection/r2<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;TK;TV;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/collection/r2;->O(Ljava/lang/Object;)I

    .line 4
    move-result v0

    .line 5
    if-gez v0, :cond_0

    .line 7
    const/4 v1, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v1, 0x0

    .line 10
    :goto_0
    if-eqz v1, :cond_1

    .line 12
    const/4 v2, 0x0

    .line 13
    goto :goto_1

    .line 14
    :cond_1
    iget-object v2, p0, Landroidx/collection/h3;->c:[Ljava/lang/Object;

    .line 16
    aget-object v2, v2, v0

    .line 18
    :goto_1
    invoke-static {v2}, Lkotlin/jvm/internal/TypeIntrinsics;->F(Ljava/lang/Object;)Z

    .line 21
    if-nez v2, :cond_2

    .line 23
    goto :goto_2

    .line 24
    :cond_2
    instance-of v3, v2, Landroidx/collection/n2;

    .line 26
    if-eqz v3, :cond_3

    .line 28
    check-cast v2, Landroidx/collection/n2;

    .line 30
    invoke-virtual {v2, p2}, Landroidx/collection/n2;->a0(Ljava/lang/Object;)Z

    .line 33
    move-object p2, v2

    .line 34
    goto :goto_2

    .line 35
    :cond_3
    invoke-static {v2, p2}, Landroidx/collection/a3;->i(Ljava/lang/Object;Ljava/lang/Object;)Landroidx/collection/n2;

    .line 38
    move-result-object p2

    .line 39
    :goto_2
    if-eqz v1, :cond_4

    .line 41
    not-int v0, v0

    .line 42
    iget-object v1, p0, Landroidx/collection/h3;->b:[Ljava/lang/Object;

    .line 44
    aput-object p1, v1, v0

    .line 46
    iget-object p0, p0, Landroidx/collection/h3;->c:[Ljava/lang/Object;

    .line 48
    aput-object p2, p0, v0

    .line 50
    return-void

    .line 51
    :cond_4
    iget-object p0, p0, Landroidx/collection/h3;->c:[Ljava/lang/Object;

    .line 53
    aput-object p2, p0, v0

    .line 55
    return-void
.end method

.method public static final synthetic b(Landroidx/collection/r2;)Landroidx/compose/runtime/collection/c;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/runtime/collection/c;

    .line 3
    invoke-direct {v0, p0}, Landroidx/compose/runtime/collection/c;-><init>(Landroidx/collection/r2;)V

    .line 6
    return-object v0
.end method

.method public static final c(Landroidx/collection/r2;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/collection/r2<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/collection/r2;->K()V

    .line 4
    return-void
.end method

.method public static d(Landroidx/collection/r2;)Landroidx/collection/r2;
    .locals 0
    .param p0    # Landroidx/collection/r2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/collection/r2<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;)",
            "Landroidx/collection/r2<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    return-object p0
.end method

.method public static e(Landroidx/collection/r2;ILkotlin/jvm/internal/DefaultConstructorMarker;)Landroidx/collection/r2;
    .locals 1

    .prologue
    .line 1
    const/4 p2, 0x1

    .line 2
    and-int/2addr p1, p2

    .line 3
    if-eqz p1, :cond_0

    .line 5
    new-instance p0, Landroidx/collection/r2;

    .line 7
    const/4 p1, 0x0

    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-direct {p0, p1, p2, v0}, Landroidx/collection/r2;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 12
    :cond_0
    return-object p0
.end method

.method public static final f(Landroidx/collection/r2;Ljava/lang/Object;)Z
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/collection/r2<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;TK;)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/collection/h3;->f(Ljava/lang/Object;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static g(Landroidx/collection/r2;Ljava/lang/Object;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/collection/r2<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/Object;",
            ")Z"
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/compose/runtime/collection/c;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 6
    return v1

    .line 7
    :cond_0
    check-cast p1, Landroidx/compose/runtime/collection/c;

    .line 9
    iget-object p1, p1, Landroidx/compose/runtime/collection/c;->a:Landroidx/collection/r2;

    .line 11
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    move-result p0

    .line 15
    if-nez p0, :cond_1

    .line 17
    return v1

    .line 18
    :cond_1
    const/4 p0, 0x1

    .line 19
    return p0
.end method

.method public static final h(Landroidx/collection/r2;Landroidx/collection/r2;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/collection/r2<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;",
            "Landroidx/collection/r2<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final i(Landroidx/collection/r2;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V
    .locals 3
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/collection/r2<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;TK;",
            "Lkotlin/jvm/functions/Function1<",
            "-TV;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/collection/h3;->p(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_1

    .line 7
    instance-of p1, p0, Landroidx/collection/n2;

    .line 9
    if-eqz p1, :cond_0

    .line 11
    check-cast p0, Landroidx/collection/z2;

    .line 13
    iget-object p1, p0, Landroidx/collection/z2;->a:[Ljava/lang/Object;

    .line 15
    iget p0, p0, Landroidx/collection/z2;->b:I

    .line 17
    const/4 v0, 0x0

    .line 18
    :goto_0
    if-ge v0, p0, :cond_1

    .line 20
    aget-object v1, p1, v0

    .line 22
    const-string v2, "null cannot be cast to non-null type V of androidx.compose.runtime.collection.MultiValueMap"

    .line 24
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    invoke-interface {p2, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    add-int/lit8 v0, v0, 0x1

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    invoke-interface {p2, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    :cond_1
    return-void
.end method

.method public static final j(Landroidx/collection/r2;Lkotlin/jvm/functions/Function1;)V
    .locals 14
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/collection/r2<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-TV;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/collection/h3;->c:[Ljava/lang/Object;

    .line 3
    iget-object p0, p0, Landroidx/collection/h3;->a:[J

    .line 5
    array-length v1, p0

    .line 6
    add-int/lit8 v1, v1, -0x2

    .line 8
    if-ltz v1, :cond_4

    .line 10
    const/4 v2, 0x0

    .line 11
    move v3, v2

    .line 12
    :goto_0
    aget-wide v4, p0, v3

    .line 14
    not-long v6, v4

    .line 15
    const/4 v8, 0x7

    .line 16
    shl-long/2addr v6, v8

    .line 17
    and-long/2addr v6, v4

    .line 18
    const-wide v8, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 23
    and-long/2addr v6, v8

    .line 24
    cmp-long v6, v6, v8

    .line 26
    if-eqz v6, :cond_3

    .line 28
    sub-int v6, v3, v1

    .line 30
    not-int v6, v6

    .line 31
    ushr-int/lit8 v6, v6, 0x1f

    .line 33
    const/16 v7, 0x8

    .line 35
    rsub-int/lit8 v6, v6, 0x8

    .line 37
    move v8, v2

    .line 38
    :goto_1
    if-ge v8, v6, :cond_2

    .line 40
    const-wide/16 v9, 0xff

    .line 42
    and-long/2addr v9, v4

    .line 43
    const-wide/16 v11, 0x80

    .line 45
    cmp-long v9, v9, v11

    .line 47
    if-gez v9, :cond_1

    .line 49
    shl-int/lit8 v9, v3, 0x3

    .line 51
    add-int/2addr v9, v8

    .line 52
    aget-object v9, v0, v9

    .line 54
    instance-of v10, v9, Landroidx/collection/n2;

    .line 56
    const-string v11, "null cannot be cast to non-null type V of androidx.compose.runtime.collection.MultiValueMap"

    .line 58
    if-eqz v10, :cond_0

    .line 60
    check-cast v9, Landroidx/collection/z2;

    .line 62
    iget-object v10, v9, Landroidx/collection/z2;->a:[Ljava/lang/Object;

    .line 64
    iget v9, v9, Landroidx/collection/z2;->b:I

    .line 66
    move v12, v2

    .line 67
    :goto_2
    if-ge v12, v9, :cond_1

    .line 69
    aget-object v13, v10, v12

    .line 71
    invoke-static {v13, v11}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 74
    invoke-interface {p1, v13}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 77
    add-int/lit8 v12, v12, 0x1

    .line 79
    goto :goto_2

    .line 80
    :cond_0
    invoke-static {v9, v11}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 83
    invoke-interface {p1, v9}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 86
    :cond_1
    shr-long/2addr v4, v7

    .line 87
    add-int/lit8 v8, v8, 0x1

    .line 89
    goto :goto_1

    .line 90
    :cond_2
    if-ne v6, v7, :cond_4

    .line 92
    :cond_3
    if-eq v3, v1, :cond_4

    .line 94
    add-int/lit8 v3, v3, 0x1

    .line 96
    goto :goto_0

    .line 97
    :cond_4
    return-void
.end method

.method public static final k(Landroidx/collection/r2;Ljava/lang/Object;)Landroidx/collection/z2;
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/collection/r2<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;TK;)",
            "Landroidx/collection/z2<",
            "TV;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/collection/h3;->p(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    if-nez p0, :cond_0

    .line 7
    invoke-static {}, Landroidx/collection/a3;->f()Landroidx/collection/z2;

    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    instance-of p1, p0, Landroidx/collection/n2;

    .line 14
    if-eqz p1, :cond_1

    .line 16
    check-cast p0, Landroidx/collection/z2;

    .line 18
    return-object p0

    .line 19
    :cond_1
    invoke-static {p0}, Landroidx/collection/a3;->m(Ljava/lang/Object;)Landroidx/collection/z2;

    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method

.method public static l(Landroidx/collection/r2;)I
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/collection/r2<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;)I"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/collection/h3;->hashCode()I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final m(Landroidx/collection/r2;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/collection/r2<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/collection/h3;->x()Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final n(Landroidx/collection/r2;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/collection/r2<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/collection/h3;->y()Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final o(Landroidx/collection/r2;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/collection/r2<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;TK;)TV;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/collection/h3;->p(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    const/4 p0, 0x0

    .line 8
    return-object p0

    .line 9
    :cond_0
    instance-of v1, v0, Landroidx/collection/n2;

    .line 11
    if-eqz v1, :cond_3

    .line 13
    check-cast v0, Landroidx/collection/n2;

    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-virtual {v0, v1}, Landroidx/collection/n2;->J0(I)Ljava/lang/Object;

    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v0}, Landroidx/collection/z2;->H()Z

    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_1

    .line 26
    invoke-virtual {p0, p1}, Landroidx/collection/r2;->l0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    :cond_1
    iget v2, v0, Landroidx/collection/z2;->b:I

    .line 31
    const/4 v3, 0x1

    .line 32
    if-ne v2, v3, :cond_2

    .line 34
    invoke-virtual {v0}, Landroidx/collection/z2;->m()Ljava/lang/Object;

    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {p0, p1, v0}, Landroidx/collection/r2;->q0(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 41
    :cond_2
    return-object v1

    .line 42
    :cond_3
    invoke-virtual {p0, p1}, Landroidx/collection/r2;->l0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    return-object v0
.end method

.method public static final p(Landroidx/collection/r2;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/collection/r2<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;TK;)TV;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/collection/h3;->p(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    const/4 p0, 0x0

    .line 8
    return-object p0

    .line 9
    :cond_0
    instance-of v1, v0, Landroidx/collection/n2;

    .line 11
    if-eqz v1, :cond_3

    .line 13
    check-cast v0, Landroidx/collection/n2;

    .line 15
    invoke-static {v0}, Landroidx/compose/runtime/collection/b;->e(Landroidx/collection/n2;)Ljava/lang/Object;

    .line 18
    move-result-object v1

    .line 19
    const-string v2, "null cannot be cast to non-null type V of androidx.compose.runtime.collection.MultiValueMap"

    .line 21
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    invoke-virtual {v0}, Landroidx/collection/z2;->H()Z

    .line 27
    move-result v2

    .line 28
    if-eqz v2, :cond_1

    .line 30
    invoke-virtual {p0, p1}, Landroidx/collection/r2;->l0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    :cond_1
    iget v2, v0, Landroidx/collection/z2;->b:I

    .line 35
    const/4 v3, 0x1

    .line 36
    if-ne v2, v3, :cond_2

    .line 38
    invoke-virtual {v0}, Landroidx/collection/z2;->m()Ljava/lang/Object;

    .line 41
    move-result-object v0

    .line 42
    invoke-virtual {p0, p1, v0}, Landroidx/collection/r2;->q0(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 45
    :cond_2
    return-object v1

    .line 46
    :cond_3
    invoke-virtual {p0, p1}, Landroidx/collection/r2;->l0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 49
    return-object v0
.end method

.method public static final q(Landroidx/collection/r2;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V
    .locals 8
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/collection/r2<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;TK;",
            "Lkotlin/jvm/functions/Function1<",
            "-TV;",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/collection/h3;->p(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_4

    .line 7
    instance-of v1, v0, Landroidx/collection/n2;

    .line 9
    if-eqz v1, :cond_3

    .line 11
    check-cast v0, Landroidx/collection/n2;

    .line 13
    iget v1, v0, Landroidx/collection/z2;->b:I

    .line 15
    iget-object v2, v0, Landroidx/collection/z2;->a:[Ljava/lang/Object;

    .line 17
    const/4 v3, 0x0

    .line 18
    invoke-static {v3, v1}, Lkotlin/ranges/RangesKt;->W1(II)Lkotlin/ranges/IntRange;

    .line 21
    move-result-object v4

    .line 22
    invoke-virtual {v4}, Lkotlin/ranges/IntProgression;->j()I

    .line 25
    move-result v5

    .line 26
    invoke-virtual {v4}, Lkotlin/ranges/IntProgression;->l()I

    .line 29
    move-result v4

    .line 30
    if-gt v5, v4, :cond_1

    .line 32
    :goto_0
    sub-int v6, v5, v3

    .line 34
    aget-object v7, v2, v5

    .line 36
    aput-object v7, v2, v6

    .line 38
    aget-object v6, v2, v5

    .line 40
    invoke-interface {p2, v6}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    move-result-object v6

    .line 44
    check-cast v6, Ljava/lang/Boolean;

    .line 46
    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    .line 49
    move-result v6

    .line 50
    if-eqz v6, :cond_0

    .line 52
    add-int/lit8 v3, v3, 0x1

    .line 54
    :cond_0
    if-eq v5, v4, :cond_1

    .line 56
    add-int/lit8 v5, v5, 0x1

    .line 58
    goto :goto_0

    .line 59
    :cond_1
    const/4 p2, 0x0

    .line 60
    sub-int v4, v1, v3

    .line 62
    invoke-static {v2, p2, v4, v1}, Lkotlin/collections/ArraysKt;->M1([Ljava/lang/Object;Ljava/lang/Object;II)V

    .line 65
    iget p2, v0, Landroidx/collection/z2;->b:I

    .line 67
    sub-int/2addr p2, v3

    .line 68
    iput p2, v0, Landroidx/collection/z2;->b:I

    .line 70
    invoke-virtual {v0}, Landroidx/collection/z2;->H()Z

    .line 73
    move-result p2

    .line 74
    if-eqz p2, :cond_2

    .line 76
    invoke-virtual {p0, p1}, Landroidx/collection/r2;->l0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 79
    :cond_2
    iget p2, v0, Landroidx/collection/z2;->b:I

    .line 81
    const/4 v1, 0x1

    .line 82
    if-ne p2, v1, :cond_4

    .line 84
    invoke-virtual {v0}, Landroidx/collection/z2;->m()Ljava/lang/Object;

    .line 87
    move-result-object p2

    .line 88
    invoke-virtual {p0, p1, p2}, Landroidx/collection/r2;->q0(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 91
    return-void

    .line 92
    :cond_3
    invoke-interface {p2, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 95
    move-result-object p2

    .line 96
    check-cast p2, Ljava/lang/Boolean;

    .line 98
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 101
    move-result p2

    .line 102
    if-eqz p2, :cond_4

    .line 104
    invoke-virtual {p0, p1}, Landroidx/collection/r2;->l0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 107
    :cond_4
    return-void
.end method

.method public static r(Landroidx/collection/r2;)Ljava/lang/String;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/collection/r2<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "MultiValueMap(map="

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 11
    const/16 p0, 0x29

    .line 13
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 16
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method

.method public static final t(Landroidx/collection/r2;)Landroidx/collection/z2;
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/collection/r2<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;)",
            "Landroidx/collection/z2<",
            "TV;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/collection/h3;->x()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-static {}, Landroidx/collection/a3;->f()Landroidx/collection/z2;

    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    new-instance v0, Landroidx/collection/n2;

    .line 14
    const/4 v1, 0x0

    .line 15
    const/4 v2, 0x0

    .line 16
    const/4 v3, 0x1

    .line 17
    invoke-direct {v0, v2, v3, v1}, Landroidx/collection/n2;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 20
    iget-object v1, p0, Landroidx/collection/h3;->c:[Ljava/lang/Object;

    .line 22
    iget-object p0, p0, Landroidx/collection/h3;->a:[J

    .line 24
    array-length v3, p0

    .line 25
    add-int/lit8 v3, v3, -0x2

    .line 27
    if-ltz v3, :cond_5

    .line 29
    move v4, v2

    .line 30
    :goto_0
    aget-wide v5, p0, v4

    .line 32
    not-long v7, v5

    .line 33
    const/4 v9, 0x7

    .line 34
    shl-long/2addr v7, v9

    .line 35
    and-long/2addr v7, v5

    .line 36
    const-wide v9, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 41
    and-long/2addr v7, v9

    .line 42
    cmp-long v7, v7, v9

    .line 44
    if-eqz v7, :cond_4

    .line 46
    sub-int v7, v4, v3

    .line 48
    not-int v7, v7

    .line 49
    ushr-int/lit8 v7, v7, 0x1f

    .line 51
    const/16 v8, 0x8

    .line 53
    rsub-int/lit8 v7, v7, 0x8

    .line 55
    move v9, v2

    .line 56
    :goto_1
    if-ge v9, v7, :cond_3

    .line 58
    const-wide/16 v10, 0xff

    .line 60
    and-long/2addr v10, v5

    .line 61
    const-wide/16 v12, 0x80

    .line 63
    cmp-long v10, v10, v12

    .line 65
    if-gez v10, :cond_2

    .line 67
    shl-int/lit8 v10, v4, 0x3

    .line 69
    add-int/2addr v10, v9

    .line 70
    aget-object v10, v1, v10

    .line 72
    instance-of v11, v10, Landroidx/collection/n2;

    .line 74
    if-eqz v11, :cond_1

    .line 76
    const-string v11, "null cannot be cast to non-null type androidx.collection.MutableObjectList<V of androidx.compose.runtime.collection.MultiValueMap>"

    .line 78
    invoke-static {v10, v11}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 81
    check-cast v10, Landroidx/collection/n2;

    .line 83
    invoke-virtual {v0, v10}, Landroidx/collection/n2;->e0(Landroidx/collection/z2;)Z

    .line 86
    goto :goto_2

    .line 87
    :cond_1
    const-string v11, "null cannot be cast to non-null type V of androidx.compose.runtime.collection.MultiValueMap"

    .line 89
    invoke-static {v10, v11}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 92
    invoke-virtual {v0, v10}, Landroidx/collection/n2;->a0(Ljava/lang/Object;)Z

    .line 95
    :cond_2
    :goto_2
    shr-long/2addr v5, v8

    .line 96
    add-int/lit8 v9, v9, 0x1

    .line 98
    goto :goto_1

    .line 99
    :cond_3
    if-ne v7, v8, :cond_5

    .line 101
    :cond_4
    if-eq v4, v3, :cond_5

    .line 103
    add-int/lit8 v4, v4, 0x1

    .line 105
    goto :goto_0

    .line 106
    :cond_5
    return-object v0
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/collection/c;->a:Landroidx/collection/r2;

    .line 3
    invoke-static {v0, p1}, Landroidx/compose/runtime/collection/c;->g(Landroidx/collection/r2;Ljava/lang/Object;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public hashCode()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/collection/c;->a:Landroidx/collection/r2;

    .line 3
    invoke-virtual {v0}, Landroidx/collection/h3;->hashCode()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final synthetic s()Landroidx/collection/r2;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/collection/c;->a:Landroidx/collection/r2;

    .line 3
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/collection/c;->a:Landroidx/collection/r2;

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/collection/c;->r(Landroidx/collection/r2;)Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
