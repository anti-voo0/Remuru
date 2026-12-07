.class public final Landroidx/compose/runtime/retain/e;
.super Ljava/lang/Object;
.source "LocalRetainedValuesStore.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLocalRetainedValuesStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocalRetainedValuesStore.kt\nandroidx/compose/runtime/retain/LocalRetainedValuesStoreKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,128:1\n1047#2,6:129\n*S KotlinDebug\n*F\n+ 1 LocalRetainedValuesStore.kt\nandroidx/compose/runtime/retain/LocalRetainedValuesStoreKt\n*L\n84#1:129,6\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u001a*\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0011\u0010\u0005\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002\u00a2\u0006\u0002\u0008\u0004H\u0007\u00a2\u0006\u0004\u0008\u0006\u0010\u0007\"\u001d\u0010\r\u001a\u0008\u0012\u0004\u0012\u00020\u00000\u00088\u0006\u00a2\u0006\u000c\n\u0004\u0008\t\u0010\n\u001a\u0004\u0008\u000b\u0010\u000c\u00a8\u0006\u000e"
    }
    d2 = {
        "Landroidx/compose/runtime/retain/z;",
        "store",
        "Lkotlin/Function0;",
        "",
        "Landroidx/compose/runtime/q;",
        "content",
        "d",
        "(Landroidx/compose/runtime/retain/z;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V",
        "Landroidx/compose/runtime/g6;",
        "a",
        "Landroidx/compose/runtime/g6;",
        "f",
        "()Landroidx/compose/runtime/g6;",
        "LocalRetainedValuesStore",
        "runtime-retain"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nLocalRetainedValuesStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocalRetainedValuesStore.kt\nandroidx/compose/runtime/retain/LocalRetainedValuesStoreKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,128:1\n1047#2,6:129\n*S KotlinDebug\n*F\n+ 1 LocalRetainedValuesStore.kt\nandroidx/compose/runtime/retain/LocalRetainedValuesStoreKt\n*L\n84#1:129,6\n*E\n"
    }
.end annotation


# static fields
.field private static final a:Landroidx/compose/runtime/g6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/g6<",
            "Landroidx/compose/runtime/retain/z;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/runtime/retain/d;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    new-instance v1, Landroidx/compose/runtime/e9;

    .line 8
    const/4 v2, 0x0

    .line 9
    invoke-direct {v1, v0, v2}, Landroidx/compose/runtime/r0;-><init>(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 12
    sput-object v1, Landroidx/compose/runtime/retain/e;->a:Landroidx/compose/runtime/g6;

    .line 14
    return-void
.end method

.method public static synthetic a(Landroidx/compose/runtime/retain/z;Lkotlin/jvm/functions/Function2;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/runtime/retain/e;->e(Landroidx/compose/runtime/retain/z;Lkotlin/jvm/functions/Function2;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static b()Landroidx/compose/runtime/retain/z;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/runtime/retain/b;->a:Landroidx/compose/runtime/retain/b;

    .line 3
    return-object v0
.end method

.method private static final c()Landroidx/compose/runtime/retain/z;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/runtime/retain/b;->a:Landroidx/compose/runtime/retain/b;

    .line 3
    return-object v0
.end method

.method public static final d(Landroidx/compose/runtime/retain/z;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V
    .locals 7
    .param p0    # Landroidx/compose/runtime/retain/z;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x1143
        key = -0x155ec693
        startOffset = 0xe94
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[0[0]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/retain/z;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "I)V"
        }
    .end annotation

    .prologue
    .line 1
    const v0, -0x155ec693

    .line 4
    invoke-interface {p2, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 7
    move-result-object p2

    .line 8
    and-int/lit8 v1, p3, 0x6

    .line 10
    const/4 v2, 0x4

    .line 11
    if-nez v1, :cond_2

    .line 13
    and-int/lit8 v1, p3, 0x8

    .line 15
    if-nez v1, :cond_0

    .line 17
    invoke-interface {p2, p0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 20
    move-result v1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-interface {p2, p0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 25
    move-result v1

    .line 26
    :goto_0
    if-eqz v1, :cond_1

    .line 28
    move v1, v2

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    const/4 v1, 0x2

    .line 31
    :goto_1
    or-int/2addr v1, p3

    .line 32
    goto :goto_2

    .line 33
    :cond_2
    move v1, p3

    .line 34
    :goto_2
    and-int/lit8 v3, p3, 0x30

    .line 36
    if-nez v3, :cond_4

    .line 38
    invoke-interface {p2, p1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 41
    move-result v3

    .line 42
    if-eqz v3, :cond_3

    .line 44
    const/16 v3, 0x20

    .line 46
    goto :goto_3

    .line 47
    :cond_3
    const/16 v3, 0x10

    .line 49
    :goto_3
    or-int/2addr v1, v3

    .line 50
    :cond_4
    and-int/lit8 v3, v1, 0x13

    .line 52
    const/4 v4, 0x1

    .line 53
    const/16 v5, 0x12

    .line 55
    const/4 v6, 0x0

    .line 56
    if-eq v3, v5, :cond_5

    .line 58
    move v3, v4

    .line 59
    goto :goto_4

    .line 60
    :cond_5
    move v3, v6

    .line 61
    :goto_4
    and-int/lit8 v5, v1, 0x1

    .line 63
    invoke-interface {p2, v3, v5}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 66
    move-result v3

    .line 67
    if-eqz v3, :cond_b

    .line 69
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 72
    move-result v3

    .line 73
    if-eqz v3, :cond_6

    .line 75
    const/4 v3, -0x1

    .line 76
    const-string v5, "androidx.compose.runtime.retain.LocalRetainedValuesStoreProvider (LocalRetainedValuesStore.kt:77)"

    .line 78
    invoke-static {v0, v1, v3, v5}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 81
    :cond_6
    sget-object v0, Landroidx/compose/runtime/retain/e;->a:Landroidx/compose/runtime/g6;

    .line 83
    invoke-virtual {v0, p0}, Landroidx/compose/runtime/g6;->e(Ljava/lang/Object;)Landroidx/compose/runtime/h6;

    .line 86
    move-result-object v0

    .line 87
    sget v3, Landroidx/compose/runtime/h6;->i:I

    .line 89
    and-int/lit8 v5, v1, 0x70

    .line 91
    or-int/2addr v3, v5

    .line 92
    invoke-static {v0, p1, p2, v3}, Landroidx/compose/runtime/y0;->f(Landroidx/compose/runtime/h6;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 95
    and-int/lit8 v0, v1, 0xe

    .line 97
    if-eq v0, v2, :cond_8

    .line 99
    and-int/lit8 v0, v1, 0x8

    .line 101
    if-eqz v0, :cond_7

    .line 103
    invoke-interface {p2, p0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 106
    move-result v0

    .line 107
    if-eqz v0, :cond_7

    .line 109
    goto :goto_5

    .line 110
    :cond_7
    move v4, v6

    .line 111
    :cond_8
    :goto_5
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 114
    move-result-object v0

    .line 115
    if-nez v4, :cond_9

    .line 117
    sget-object v1, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 119
    invoke-virtual {v1}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 122
    move-result-object v1

    .line 123
    if-ne v0, v1, :cond_a

    .line 125
    :cond_9
    new-instance v0, Landroidx/compose/runtime/retain/k;

    .line 127
    invoke-direct {v0, p0, p2}, Landroidx/compose/runtime/retain/k;-><init>(Landroidx/compose/runtime/retain/z;Landroidx/compose/runtime/h0;)V

    .line 130
    invoke-interface {p2, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 133
    :cond_a
    check-cast v0, Landroidx/compose/runtime/retain/k;

    .line 135
    invoke-virtual {v0, p2}, Landroidx/compose/runtime/retain/k;->d(Landroidx/compose/runtime/h0;)V

    .line 138
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 141
    move-result v0

    .line 142
    if-eqz v0, :cond_c

    .line 144
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 147
    goto :goto_6

    .line 148
    :cond_b
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->E()V

    .line 151
    :cond_c
    :goto_6
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 154
    move-result-object p2

    .line 155
    if-eqz p2, :cond_d

    .line 157
    new-instance v0, Landroidx/compose/runtime/retain/c;

    .line 159
    invoke-direct {v0, p0, p1, p3}, Landroidx/compose/runtime/retain/c;-><init>(Landroidx/compose/runtime/retain/z;Lkotlin/jvm/functions/Function2;I)V

    .line 162
    check-cast p2, Landroidx/compose/runtime/m6;

    .line 164
    invoke-virtual {p2, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 167
    :cond_d
    return-void
.end method

.method private static final e(Landroidx/compose/runtime/retain/z;Lkotlin/jvm/functions/Function2;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    or-int/lit8 p2, p2, 0x1

    .line 3
    invoke-static {p2}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result p2

    .line 7
    invoke-static {p0, p1, p3, p2}, Landroidx/compose/runtime/retain/e;->d(Landroidx/compose/runtime/retain/z;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    return-object p0
.end method

.method public static final f()Landroidx/compose/runtime/g6;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/runtime/g6<",
            "Landroidx/compose/runtime/retain/z;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/runtime/retain/e;->a:Landroidx/compose/runtime/g6;

    .line 3
    return-object v0
.end method
