.class public final Landroidx/savedstate/serialization/j;
.super Lkotlinx/serialization/encoding/a;
.source "SavedStateDecoder.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSavedStateDecoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SavedStateDecoder.kt\nandroidx/savedstate/serialization/SavedStateDecoder\n+ 2 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n*L\n1#1,215:1\n90#2:216\n90#2:217\n90#2:218\n90#2:219\n90#2:220\n90#2:221\n90#2:222\n90#2:223\n90#2:224\n90#2:225\n90#2:226\n90#2:227\n90#2:228\n90#2:229\n90#2:230\n90#2:231\n90#2:232\n90#2:233\n90#2:234\n90#2:235\n90#2:236\n90#2:237\n90#2:238\n*S KotlinDebug\n*F\n+ 1 SavedStateDecoder.kt\nandroidx/savedstate/serialization/SavedStateDecoder\n*L\n92#1:216\n116#1:217\n118#1:218\n120#1:219\n122#1:220\n124#1:221\n126#1:222\n128#1:223\n130#1:224\n132#1:225\n134#1:226\n137#1:227\n141#1:228\n145#1:229\n149#1:230\n153#1:231\n157#1:232\n161#1:233\n165#1:234\n169#1:235\n177#1:236\n184#1:237\n100#1:238\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00bc\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0018\n\u0002\u0008\u0002\n\u0002\u0010\u0019\n\u0002\u0008\u0002\n\u0002\u0010\u0013\n\u0002\u0008\u0002\n\u0002\u0010\u0014\n\u0002\u0008\u0002\n\u0002\u0010\u0015\n\u0002\u0008\u0002\n\u0002\u0010\u0016\n\u0002\u0008\u0002\n\u0002\u0010\u0011\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0005\n\u0002\u0008\u0002\n\u0002\u0010\n\n\u0002\u0008\u0004\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0002\n\u0002\u0010\u0006\n\u0002\u0008\u0002\n\u0002\u0010\u000c\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0015\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\n0\tH\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0015\u0010\u000e\u001a\u0008\u0012\u0004\u0012\u00020\r0\tH\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000cJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0002\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0002\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0002\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0002\u00a2\u0006\u0004\u0008\u001f\u0010 J\u0015\u0010\"\u001a\u0008\u0012\u0004\u0012\u00020\r0!H\u0002\u00a2\u0006\u0004\u0008\"\u0010#J%\u0010&\u001a\u0004\u0018\u00018\u0000\"\u0004\u0008\u0000\u0010\u001f2\u000c\u0010%\u001a\u0008\u0012\u0004\u0012\u00028\u00000$H\u0002\u00a2\u0006\u0004\u0008&\u0010\'J\u0017\u0010*\u001a\u00020\n2\u0006\u0010)\u001a\u00020(H\u0016\u00a2\u0006\u0004\u0008*\u0010+J\u000f\u0010-\u001a\u00020,H\u0016\u00a2\u0006\u0004\u0008-\u0010.J\u000f\u00100\u001a\u00020/H\u0016\u00a2\u0006\u0004\u00080\u00101J\u000f\u00103\u001a\u000202H\u0016\u00a2\u0006\u0004\u00083\u00104J\u000f\u00105\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u00085\u00106J\u000f\u00108\u001a\u000207H\u0016\u00a2\u0006\u0004\u00088\u00109J\u000f\u0010;\u001a\u00020:H\u0016\u00a2\u0006\u0004\u0008;\u0010<J\u000f\u0010>\u001a\u00020=H\u0016\u00a2\u0006\u0004\u0008>\u0010?J\u000f\u0010A\u001a\u00020@H\u0016\u00a2\u0006\u0004\u0008A\u0010BJ\u000f\u0010C\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008C\u0010DJ\u0017\u0010F\u001a\u00020\n2\u0006\u0010E\u001a\u00020(H\u0016\u00a2\u0006\u0004\u0008F\u0010+J\u0017\u0010H\u001a\u00020G2\u0006\u0010)\u001a\u00020(H\u0016\u00a2\u0006\u0004\u0008H\u0010IJ\u000f\u0010J\u001a\u00020,H\u0016\u00a2\u0006\u0004\u0008J\u0010.J#\u0010K\u001a\u00028\u0000\"\u0004\u0008\u0000\u0010\u001f2\u000c\u0010%\u001a\u0008\u0012\u0004\u0012\u00028\u00000$H\u0016\u00a2\u0006\u0004\u0008K\u0010\'R\u001e\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008L\u0010M\u001a\u0004\u0008N\u0010OR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008P\u0010QR$\u0010V\u001a\u00020\r2\u0006\u0010R\u001a\u00020\r8\u0000@BX\u0080\u000e\u00a2\u0006\u000c\n\u0004\u0008S\u0010T\u001a\u0004\u0008U\u0010DR\u0016\u0010X\u001a\u00020\n8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00088\u0010WR\u001a\u0010^\u001a\u00020Y8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008Z\u0010[\u001a\u0004\u0008\\\u0010]\u00a8\u0006_"
    }
    d2 = {
        "Landroidx/savedstate/serialization/j;",
        "Lkotlinx/serialization/encoding/a;",
        "Landroid/os/Bundle;",
        "Landroidx/savedstate/SavedState;",
        "savedState",
        "Landroidx/savedstate/serialization/h;",
        "configuration",
        "<init>",
        "(Landroid/os/Bundle;Landroidx/savedstate/serialization/h;)V",
        "",
        "",
        "S",
        "()Ljava/util/List;",
        "",
        "V",
        "",
        "K",
        "()[Z",
        "",
        "L",
        "()[C",
        "",
        "M",
        "()[D",
        "",
        "P",
        "()[F",
        "",
        "R",
        "()[I",
        "",
        "T",
        "()[J",
        "",
        "U",
        "()[Ljava/lang/String;",
        "Lkotlinx/serialization/e;",
        "deserializer",
        "Q",
        "(Lkotlinx/serialization/e;)Ljava/lang/Object;",
        "Lkotlinx/serialization/descriptors/f;",
        "descriptor",
        "u",
        "(Lkotlinx/serialization/descriptors/f;)I",
        "",
        "y",
        "()Z",
        "",
        "F",
        "()B",
        "",
        "l",
        "()S",
        "s",
        "()I",
        "",
        "g",
        "()J",
        "",
        "w",
        "()F",
        "",
        "m",
        "()D",
        "",
        "n",
        "()C",
        "p",
        "()Ljava/lang/String;",
        "enumDescriptor",
        "r",
        "Lkotlinx/serialization/encoding/d;",
        "b",
        "(Lkotlinx/serialization/descriptors/f;)Lkotlinx/serialization/encoding/d;",
        "B",
        "E",
        "d",
        "Landroid/os/Bundle;",
        "X",
        "()Landroid/os/Bundle;",
        "e",
        "Landroidx/savedstate/serialization/h;",
        "value",
        "f",
        "Ljava/lang/String;",
        "W",
        "key",
        "I",
        "index",
        "Lkotlinx/serialization/modules/f;",
        "h",
        "Lkotlinx/serialization/modules/f;",
        "a",
        "()Lkotlinx/serialization/modules/f;",
        "serializersModule",
        "savedstate_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nSavedStateDecoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SavedStateDecoder.kt\nandroidx/savedstate/serialization/SavedStateDecoder\n+ 2 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n*L\n1#1,215:1\n90#2:216\n90#2:217\n90#2:218\n90#2:219\n90#2:220\n90#2:221\n90#2:222\n90#2:223\n90#2:224\n90#2:225\n90#2:226\n90#2:227\n90#2:228\n90#2:229\n90#2:230\n90#2:231\n90#2:232\n90#2:233\n90#2:234\n90#2:235\n90#2:236\n90#2:237\n90#2:238\n*S KotlinDebug\n*F\n+ 1 SavedStateDecoder.kt\nandroidx/savedstate/serialization/SavedStateDecoder\n*L\n92#1:216\n116#1:217\n118#1:218\n120#1:219\n122#1:220\n124#1:221\n126#1:222\n128#1:223\n130#1:224\n132#1:225\n134#1:226\n137#1:227\n141#1:228\n145#1:229\n149#1:230\n153#1:231\n157#1:232\n161#1:233\n165#1:234\n169#1:235\n177#1:236\n184#1:237\n100#1:238\n*E\n"
    }
.end annotation


# instance fields
.field private final d:Landroid/os/Bundle;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final e:Landroidx/savedstate/serialization/h;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private f:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private g:I

.field private final h:Lkotlinx/serialization/modules/f;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/os/Bundle;Landroidx/savedstate/serialization/h;)V
    .locals 1
    .param p1    # Landroid/os/Bundle;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/savedstate/serialization/h;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "savedState"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "configuration"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    iput-object p1, p0, Landroidx/savedstate/serialization/j;->d:Landroid/os/Bundle;

    .line 16
    iput-object p2, p0, Landroidx/savedstate/serialization/j;->e:Landroidx/savedstate/serialization/h;

    .line 18
    const-string p1, ""

    .line 20
    iput-object p1, p0, Landroidx/savedstate/serialization/j;->f:Ljava/lang/String;

    .line 22
    invoke-virtual {p2}, Landroidx/savedstate/serialization/h;->c()Lkotlinx/serialization/modules/f;

    .line 25
    move-result-object p1

    .line 26
    iput-object p1, p0, Landroidx/savedstate/serialization/j;->h:Lkotlinx/serialization/modules/f;

    .line 28
    return-void
.end method

.method private final K()[Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/savedstate/serialization/j;->d:Landroid/os/Bundle;

    .line 3
    const-string v1, "source"

    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Landroidx/savedstate/serialization/j;->f:Ljava/lang/String;

    .line 10
    invoke-static {v0, v1}, Landroidx/savedstate/f;->l(Landroid/os/Bundle;Ljava/lang/String;)[Z

    .line 13
    move-result-object v0

    .line 14
    return-object v0
.end method

.method private final L()[C
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/savedstate/serialization/j;->d:Landroid/os/Bundle;

    .line 3
    const-string v1, "source"

    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Landroidx/savedstate/serialization/j;->f:Ljava/lang/String;

    .line 10
    invoke-static {v0, v1}, Landroidx/savedstate/f;->p(Landroid/os/Bundle;Ljava/lang/String;)[C

    .line 13
    move-result-object v0

    .line 14
    return-object v0
.end method

.method private final M()[D
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/savedstate/serialization/j;->d:Landroid/os/Bundle;

    .line 3
    const-string v1, "source"

    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Landroidx/savedstate/serialization/j;->f:Ljava/lang/String;

    .line 10
    invoke-static {v0, v1}, Landroidx/savedstate/f;->z(Landroid/os/Bundle;Ljava/lang/String;)[D

    .line 13
    move-result-object v0

    .line 14
    return-object v0
.end method

.method private static final N(Lkotlinx/serialization/descriptors/f;I)Z
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0, p1}, Lkotlinx/serialization/descriptors/f;->i(I)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final O(Landroidx/savedstate/serialization/j;Lkotlinx/serialization/descriptors/f;I)Z
    .locals 1

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/savedstate/serialization/j;->d:Landroid/os/Bundle;

    .line 3
    const-string v0, "source"

    .line 5
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    invoke-interface {p1, p2}, Lkotlinx/serialization/descriptors/f;->f(I)Ljava/lang/String;

    .line 11
    move-result-object p1

    .line 12
    invoke-static {p0, p1}, Landroidx/savedstate/f;->c(Landroid/os/Bundle;Ljava/lang/String;)Z

    .line 15
    move-result p0

    .line 16
    return p0
.end method

.method private final P()[F
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/savedstate/serialization/j;->d:Landroid/os/Bundle;

    .line 3
    const-string v1, "source"

    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Landroidx/savedstate/serialization/j;->f:Ljava/lang/String;

    .line 10
    invoke-static {v0, v1}, Landroidx/savedstate/f;->D(Landroid/os/Bundle;Ljava/lang/String;)[F

    .line 13
    move-result-object v0

    .line 14
    return-object v0
.end method

.method private final Q(Lkotlinx/serialization/e;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlinx/serialization/e<",
            "+TT;>;)TT;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/savedstate/serialization/l;->a(Landroidx/savedstate/serialization/j;Lkotlinx/serialization/e;)Ljava/lang/Object;

    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_9

    .line 7
    invoke-interface {p1}, Lkotlinx/serialization/e;->a()Lkotlinx/serialization/descriptors/f;

    .line 10
    move-result-object p1

    .line 11
    invoke-static {}, Landroidx/savedstate/serialization/d;->f()Lkotlinx/serialization/descriptors/f;

    .line 14
    move-result-object v0

    .line 15
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 21
    invoke-direct {p0}, Landroidx/savedstate/serialization/j;->S()Ljava/util/List;

    .line 24
    move-result-object p1

    .line 25
    return-object p1

    .line 26
    :cond_0
    invoke-static {}, Landroidx/savedstate/serialization/d;->j()Lkotlinx/serialization/descriptors/f;

    .line 29
    move-result-object v0

    .line 30
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_1

    .line 36
    invoke-direct {p0}, Landroidx/savedstate/serialization/j;->V()Ljava/util/List;

    .line 39
    move-result-object p1

    .line 40
    return-object p1

    .line 41
    :cond_1
    invoke-static {}, Landroidx/savedstate/serialization/d;->a()Lkotlinx/serialization/descriptors/f;

    .line 44
    move-result-object v0

    .line 45
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 48
    move-result v0

    .line 49
    if-eqz v0, :cond_2

    .line 51
    invoke-direct {p0}, Landroidx/savedstate/serialization/j;->K()[Z

    .line 54
    move-result-object p1

    .line 55
    return-object p1

    .line 56
    :cond_2
    invoke-static {}, Landroidx/savedstate/serialization/d;->b()Lkotlinx/serialization/descriptors/f;

    .line 59
    move-result-object v0

    .line 60
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 63
    move-result v0

    .line 64
    if-eqz v0, :cond_3

    .line 66
    invoke-direct {p0}, Landroidx/savedstate/serialization/j;->L()[C

    .line 69
    move-result-object p1

    .line 70
    return-object p1

    .line 71
    :cond_3
    invoke-static {}, Landroidx/savedstate/serialization/d;->c()Lkotlinx/serialization/descriptors/f;

    .line 74
    move-result-object v0

    .line 75
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 78
    move-result v0

    .line 79
    if-eqz v0, :cond_4

    .line 81
    invoke-direct {p0}, Landroidx/savedstate/serialization/j;->M()[D

    .line 84
    move-result-object p1

    .line 85
    return-object p1

    .line 86
    :cond_4
    invoke-static {}, Landroidx/savedstate/serialization/d;->d()Lkotlinx/serialization/descriptors/f;

    .line 89
    move-result-object v0

    .line 90
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 93
    move-result v0

    .line 94
    if-eqz v0, :cond_5

    .line 96
    invoke-direct {p0}, Landroidx/savedstate/serialization/j;->P()[F

    .line 99
    move-result-object p1

    .line 100
    return-object p1

    .line 101
    :cond_5
    invoke-static {}, Landroidx/savedstate/serialization/d;->e()Lkotlinx/serialization/descriptors/f;

    .line 104
    move-result-object v0

    .line 105
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 108
    move-result v0

    .line 109
    if-eqz v0, :cond_6

    .line 111
    invoke-direct {p0}, Landroidx/savedstate/serialization/j;->R()[I

    .line 114
    move-result-object p1

    .line 115
    return-object p1

    .line 116
    :cond_6
    invoke-static {}, Landroidx/savedstate/serialization/d;->g()Lkotlinx/serialization/descriptors/f;

    .line 119
    move-result-object v0

    .line 120
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 123
    move-result v0

    .line 124
    if-eqz v0, :cond_7

    .line 126
    invoke-direct {p0}, Landroidx/savedstate/serialization/j;->T()[J

    .line 129
    move-result-object p1

    .line 130
    return-object p1

    .line 131
    :cond_7
    invoke-static {}, Landroidx/savedstate/serialization/d;->h()Lkotlinx/serialization/descriptors/f;

    .line 134
    move-result-object v0

    .line 135
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 138
    move-result p1

    .line 139
    if-eqz p1, :cond_8

    .line 141
    invoke-direct {p0}, Landroidx/savedstate/serialization/j;->U()[Ljava/lang/String;

    .line 144
    move-result-object p1

    .line 145
    return-object p1

    .line 146
    :cond_8
    const/4 p1, 0x0

    .line 147
    return-object p1

    .line 148
    :cond_9
    return-object v0
.end method

.method private final R()[I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/savedstate/serialization/j;->d:Landroid/os/Bundle;

    .line 3
    const-string v1, "source"

    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Landroidx/savedstate/serialization/j;->f:Ljava/lang/String;

    .line 10
    invoke-static {v0, v1}, Landroidx/savedstate/f;->H(Landroid/os/Bundle;Ljava/lang/String;)[I

    .line 13
    move-result-object v0

    .line 14
    return-object v0
.end method

.method private final S()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/savedstate/serialization/j;->d:Landroid/os/Bundle;

    .line 3
    const-string v1, "source"

    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Landroidx/savedstate/serialization/j;->f:Ljava/lang/String;

    .line 10
    invoke-static {v0, v1}, Landroidx/savedstate/f;->J(Landroid/os/Bundle;Ljava/lang/String;)Ljava/util/List;

    .line 13
    move-result-object v0

    .line 14
    return-object v0
.end method

.method private final T()[J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/savedstate/serialization/j;->d:Landroid/os/Bundle;

    .line 3
    const-string v1, "source"

    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Landroidx/savedstate/serialization/j;->f:Ljava/lang/String;

    .line 10
    invoke-static {v0, v1}, Landroidx/savedstate/f;->R(Landroid/os/Bundle;Ljava/lang/String;)[J

    .line 13
    move-result-object v0

    .line 14
    return-object v0
.end method

.method private final U()[Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/savedstate/serialization/j;->d:Landroid/os/Bundle;

    .line 3
    const-string v1, "source"

    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Landroidx/savedstate/serialization/j;->f:Ljava/lang/String;

    .line 10
    invoke-static {v0, v1}, Landroidx/savedstate/f;->v0(Landroid/os/Bundle;Ljava/lang/String;)[Ljava/lang/String;

    .line 13
    move-result-object v0

    .line 14
    return-object v0
.end method

.method private final V()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/savedstate/serialization/j;->d:Landroid/os/Bundle;

    .line 3
    const-string v1, "source"

    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Landroidx/savedstate/serialization/j;->f:Ljava/lang/String;

    .line 10
    invoke-static {v0, v1}, Landroidx/savedstate/f;->x0(Landroid/os/Bundle;Ljava/lang/String;)Ljava/util/List;

    .line 13
    move-result-object v0

    .line 14
    return-object v0
.end method


# virtual methods
.method public B()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/savedstate/serialization/j;->d:Landroid/os/Bundle;

    .line 3
    const-string v1, "source"

    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Landroidx/savedstate/serialization/j;->f:Ljava/lang/String;

    .line 10
    invoke-static {v0, v1}, Landroidx/savedstate/f;->C0(Landroid/os/Bundle;Ljava/lang/String;)Z

    .line 13
    move-result v0

    .line 14
    xor-int/lit8 v0, v0, 0x1

    .line 16
    return v0
.end method

.method public E(Lkotlinx/serialization/e;)Ljava/lang/Object;
    .locals 1
    .param p1    # Lkotlinx/serialization/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlinx/serialization/e<",
            "+TT;>;)TT;"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "deserializer"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0, p1}, Landroidx/savedstate/serialization/j;->Q(Lkotlinx/serialization/e;)Ljava/lang/Object;

    .line 9
    move-result-object v0

    .line 10
    if-nez v0, :cond_0

    .line 12
    invoke-static {p0, p1}, Lkotlinx/serialization/encoding/f$a;->b(Lkotlinx/serialization/encoding/f;Lkotlinx/serialization/e;)Ljava/lang/Object;

    .line 15
    move-result-object p1

    .line 16
    return-object p1

    .line 17
    :cond_0
    return-object v0
.end method

.method public F()B
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/savedstate/serialization/j;->d:Landroid/os/Bundle;

    .line 3
    const-string v1, "source"

    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Landroidx/savedstate/serialization/j;->f:Ljava/lang/String;

    .line 10
    invoke-static {v0, v1}, Landroidx/savedstate/f;->G(Landroid/os/Bundle;Ljava/lang/String;)I

    .line 13
    move-result v0

    .line 14
    int-to-byte v0, v0

    .line 15
    return v0
.end method

.method public final W()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/savedstate/serialization/j;->f:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final X()Landroid/os/Bundle;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/savedstate/serialization/j;->d:Landroid/os/Bundle;

    .line 3
    return-object v0
.end method

.method public a()Lkotlinx/serialization/modules/f;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/savedstate/serialization/j;->h:Lkotlinx/serialization/modules/f;

    .line 3
    return-object v0
.end method

.method public b(Lkotlinx/serialization/descriptors/f;)Lkotlinx/serialization/encoding/d;
    .locals 2
    .param p1    # Lkotlinx/serialization/descriptors/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "descriptor"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object p1, p0, Landroidx/savedstate/serialization/j;->f:Ljava/lang/String;

    .line 8
    const-string v0, ""

    .line 10
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 13
    move-result p1

    .line 14
    if-eqz p1, :cond_0

    .line 16
    return-object p0

    .line 17
    :cond_0
    iget-object p1, p0, Landroidx/savedstate/serialization/j;->d:Landroid/os/Bundle;

    .line 19
    const-string v0, "source"

    .line 21
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    iget-object v0, p0, Landroidx/savedstate/serialization/j;->f:Ljava/lang/String;

    .line 26
    invoke-static {p1, v0}, Landroidx/savedstate/f;->g0(Landroid/os/Bundle;Ljava/lang/String;)Landroid/os/Bundle;

    .line 29
    move-result-object p1

    .line 30
    iget-object v0, p0, Landroidx/savedstate/serialization/j;->e:Landroidx/savedstate/serialization/h;

    .line 32
    new-instance v1, Landroidx/savedstate/serialization/j;

    .line 34
    invoke-direct {v1, p1, v0}, Landroidx/savedstate/serialization/j;-><init>(Landroid/os/Bundle;Landroidx/savedstate/serialization/h;)V

    .line 37
    return-object v1
.end method

.method public g()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/savedstate/serialization/j;->d:Landroid/os/Bundle;

    .line 3
    const-string v1, "source"

    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Landroidx/savedstate/serialization/j;->f:Ljava/lang/String;

    .line 10
    invoke-static {v0, v1}, Landroidx/savedstate/f;->Q(Landroid/os/Bundle;Ljava/lang/String;)J

    .line 13
    move-result-wide v0

    .line 14
    return-wide v0
.end method

.method public l()S
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/savedstate/serialization/j;->d:Landroid/os/Bundle;

    .line 3
    const-string v1, "source"

    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Landroidx/savedstate/serialization/j;->f:Ljava/lang/String;

    .line 10
    invoke-static {v0, v1}, Landroidx/savedstate/f;->G(Landroid/os/Bundle;Ljava/lang/String;)I

    .line 13
    move-result v0

    .line 14
    int-to-short v0, v0

    .line 15
    return v0
.end method

.method public m()D
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/savedstate/serialization/j;->d:Landroid/os/Bundle;

    .line 3
    const-string v1, "source"

    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Landroidx/savedstate/serialization/j;->f:Ljava/lang/String;

    .line 10
    invoke-static {v0, v1}, Landroidx/savedstate/f;->y(Landroid/os/Bundle;Ljava/lang/String;)D

    .line 13
    move-result-wide v0

    .line 14
    return-wide v0
.end method

.method public n()C
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/savedstate/serialization/j;->d:Landroid/os/Bundle;

    .line 3
    const-string v1, "source"

    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Landroidx/savedstate/serialization/j;->f:Ljava/lang/String;

    .line 10
    invoke-static {v0, v1}, Landroidx/savedstate/f;->o(Landroid/os/Bundle;Ljava/lang/String;)C

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public p()Ljava/lang/String;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/savedstate/serialization/j;->d:Landroid/os/Bundle;

    .line 3
    const-string v1, "source"

    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Landroidx/savedstate/serialization/j;->f:Ljava/lang/String;

    .line 10
    invoke-static {v0, v1}, Landroidx/savedstate/f;->u0(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/String;

    .line 13
    move-result-object v0

    .line 14
    return-object v0
.end method

.method public r(Lkotlinx/serialization/descriptors/f;)I
    .locals 1
    .param p1    # Lkotlinx/serialization/descriptors/f;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "enumDescriptor"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object p1, p0, Landroidx/savedstate/serialization/j;->d:Landroid/os/Bundle;

    .line 8
    const-string v0, "source"

    .line 10
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    iget-object v0, p0, Landroidx/savedstate/serialization/j;->f:Ljava/lang/String;

    .line 15
    invoke-static {p1, v0}, Landroidx/savedstate/f;->G(Landroid/os/Bundle;Ljava/lang/String;)I

    .line 18
    move-result p1

    .line 19
    return p1
.end method

.method public s()I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/savedstate/serialization/j;->d:Landroid/os/Bundle;

    .line 3
    const-string v1, "source"

    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Landroidx/savedstate/serialization/j;->f:Ljava/lang/String;

    .line 10
    invoke-static {v0, v1}, Landroidx/savedstate/f;->G(Landroid/os/Bundle;Ljava/lang/String;)I

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public u(Lkotlinx/serialization/descriptors/f;)I
    .locals 2
    .param p1    # Lkotlinx/serialization/descriptors/f;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "descriptor"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-interface {p1}, Lkotlinx/serialization/descriptors/f;->U()Lkotlinx/serialization/descriptors/n;

    .line 9
    move-result-object v0

    .line 10
    sget-object v1, Lkotlinx/serialization/descriptors/o$b;->a:Lkotlinx/serialization/descriptors/o$b;

    .line 12
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_1

    .line 18
    invoke-interface {p1}, Lkotlinx/serialization/descriptors/f;->U()Lkotlinx/serialization/descriptors/n;

    .line 21
    move-result-object v0

    .line 22
    sget-object v1, Lkotlinx/serialization/descriptors/o$c;->a:Lkotlinx/serialization/descriptors/o$c;

    .line 24
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_0

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    invoke-interface {p1}, Lkotlinx/serialization/descriptors/f;->e()I

    .line 34
    move-result v0

    .line 35
    goto :goto_1

    .line 36
    :cond_1
    :goto_0
    iget-object v0, p0, Landroidx/savedstate/serialization/j;->d:Landroid/os/Bundle;

    .line 38
    const-string v1, "source"

    .line 40
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 43
    invoke-virtual {v0}, Landroid/os/BaseBundle;->size()I

    .line 46
    move-result v0

    .line 47
    :goto_1
    iget v1, p0, Landroidx/savedstate/serialization/j;->g:I

    .line 49
    if-ge v1, v0, :cond_2

    .line 51
    invoke-interface {p1, v1}, Lkotlinx/serialization/descriptors/f;->i(I)Z

    .line 54
    move-result v1

    .line 55
    if-eqz v1, :cond_2

    .line 57
    iget v1, p0, Landroidx/savedstate/serialization/j;->g:I

    .line 59
    invoke-static {p0, p1, v1}, Landroidx/savedstate/serialization/j;->O(Landroidx/savedstate/serialization/j;Lkotlinx/serialization/descriptors/f;I)Z

    .line 62
    move-result v1

    .line 63
    if-nez v1, :cond_2

    .line 65
    iget v1, p0, Landroidx/savedstate/serialization/j;->g:I

    .line 67
    add-int/lit8 v1, v1, 0x1

    .line 69
    iput v1, p0, Landroidx/savedstate/serialization/j;->g:I

    .line 71
    goto :goto_1

    .line 72
    :cond_2
    iget v1, p0, Landroidx/savedstate/serialization/j;->g:I

    .line 74
    if-ge v1, v0, :cond_3

    .line 76
    invoke-interface {p1, v1}, Lkotlinx/serialization/descriptors/f;->f(I)Ljava/lang/String;

    .line 79
    move-result-object p1

    .line 80
    iput-object p1, p0, Landroidx/savedstate/serialization/j;->f:Ljava/lang/String;

    .line 82
    iget p1, p0, Landroidx/savedstate/serialization/j;->g:I

    .line 84
    add-int/lit8 v0, p1, 0x1

    .line 86
    iput v0, p0, Landroidx/savedstate/serialization/j;->g:I

    .line 88
    return p1

    .line 89
    :cond_3
    const/4 p1, -0x1

    .line 90
    return p1
.end method

.method public w()F
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/savedstate/serialization/j;->d:Landroid/os/Bundle;

    .line 3
    const-string v1, "source"

    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Landroidx/savedstate/serialization/j;->f:Ljava/lang/String;

    .line 10
    invoke-static {v0, v1}, Landroidx/savedstate/f;->C(Landroid/os/Bundle;Ljava/lang/String;)F

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public y()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/savedstate/serialization/j;->d:Landroid/os/Bundle;

    .line 3
    const-string v1, "source"

    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Landroidx/savedstate/serialization/j;->f:Ljava/lang/String;

    .line 10
    invoke-static {v0, v1}, Landroidx/savedstate/f;->k(Landroid/os/Bundle;Ljava/lang/String;)Z

    .line 13
    move-result v0

    .line 14
    return v0
.end method
