.class public final Landroidx/compose/material/z9;
.super Ljava/lang/Object;
.source "Menu.kt"

# interfaces
.implements Landroidx/compose/ui/window/v;


# annotations
.annotation build Landroidx/compose/runtime/z2;
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Menu.kt\nandroidx/compose/material/DropdownMenuPositionProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 6 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n*L\n1#1,387:1\n1#2:388\n54#3:389\n54#3:391\n54#3:393\n54#3:396\n59#3:399\n59#3:401\n59#3:403\n59#3:406\n54#3:409\n59#3:411\n85#4:390\n85#4:392\n85#4:394\n85#4:397\n90#4:400\n90#4:402\n90#4:404\n90#4:407\n85#4:410\n90#4:412\n80#4:414\n183#5:395\n184#5:398\n183#5:405\n184#5:408\n32#6:413\n*S KotlinDebug\n*F\n+ 1 Menu.kt\nandroidx/compose/material/DropdownMenuPositionProvider\n*L\n337#1:389\n338#1:391\n356#1:393\n360#1:396\n365#1:399\n366#1:401\n367#1:403\n377#1:406\n382#1:409\n382#1:411\n337#1:390\n338#1:392\n356#1:394\n360#1:397\n365#1:400\n366#1:402\n367#1:404\n377#1:407\n382#1:410\n382#1:412\n384#1:414\n360#1:395\n360#1:398\n375#1:405\n375#1:408\n384#1:413\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u000b\u0008\u0081\u0008\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u001a\u0008\u0002\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00080\u0006\u00a2\u0006\u0004\u0008\n\u0010\u000bJ/\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000c\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004H\u00c6\u0003\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\"\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00080\u0006H\u00c6\u0003\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ@\u0010\u001b\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u001a\u0008\u0002\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00080\u0006H\u00c6\u0001\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dH\u00d6\u0001\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u0010\u0010!\u001a\u00020 H\u00d6\u0001\u00a2\u0006\u0004\u0008!\u0010\"J\u001a\u0010&\u001a\u00020%2\u0008\u0010$\u001a\u0004\u0018\u00010#H\u00d6\u0003\u00a2\u0006\u0004\u0008&\u0010\'R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0013\u0010(\u001a\u0004\u0008)\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008*\u0010+\u001a\u0004\u0008,\u0010\u0018R)\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00080\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008-\u0010.\u001a\u0004\u0008/\u0010\u001a\u00a8\u00060"
    }
    d2 = {
        "Landroidx/compose/material/z9;",
        "Landroidx/compose/ui/window/v;",
        "Landroidx/compose/ui/unit/k;",
        "contentOffset",
        "Landroidx/compose/ui/unit/e;",
        "density",
        "Lkotlin/Function2;",
        "Landroidx/compose/ui/unit/t;",
        "",
        "onPositionCalculated",
        "<init>",
        "(JLandroidx/compose/ui/unit/e;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "anchorBounds",
        "Landroidx/compose/ui/unit/v;",
        "windowSize",
        "Landroidx/compose/ui/unit/x;",
        "layoutDirection",
        "popupContentSize",
        "Landroidx/compose/ui/unit/r;",
        "a",
        "(Landroidx/compose/ui/unit/t;JLandroidx/compose/ui/unit/x;J)J",
        "d",
        "()J",
        "e",
        "()Landroidx/compose/ui/unit/e;",
        "f",
        "()Lkotlin/jvm/functions/Function2;",
        "g",
        "(JLandroidx/compose/ui/unit/e;Lkotlin/jvm/functions/Function2;)Landroidx/compose/material/z9;",
        "",
        "toString",
        "()Ljava/lang/String;",
        "",
        "hashCode",
        "()I",
        "",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "J",
        "i",
        "b",
        "Landroidx/compose/ui/unit/e;",
        "j",
        "c",
        "Lkotlin/jvm/functions/Function2;",
        "k",
        "material"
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
        "SMAP\nMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Menu.kt\nandroidx/compose/material/DropdownMenuPositionProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 6 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n*L\n1#1,387:1\n1#2:388\n54#3:389\n54#3:391\n54#3:393\n54#3:396\n59#3:399\n59#3:401\n59#3:403\n59#3:406\n54#3:409\n59#3:411\n85#4:390\n85#4:392\n85#4:394\n85#4:397\n90#4:400\n90#4:402\n90#4:404\n90#4:407\n85#4:410\n90#4:412\n80#4:414\n183#5:395\n184#5:398\n183#5:405\n184#5:408\n32#6:413\n*S KotlinDebug\n*F\n+ 1 Menu.kt\nandroidx/compose/material/DropdownMenuPositionProvider\n*L\n337#1:389\n338#1:391\n356#1:393\n360#1:396\n365#1:399\n366#1:401\n367#1:403\n377#1:406\n382#1:409\n382#1:411\n337#1:390\n338#1:392\n356#1:394\n360#1:397\n365#1:400\n366#1:402\n367#1:404\n377#1:407\n382#1:410\n382#1:412\n384#1:414\n360#1:395\n360#1:398\n375#1:405\n375#1:408\n384#1:413\n*E\n"
    }
.end annotation


# static fields
.field public static final d:I


# instance fields
.field private final a:J

.field private final b:Landroidx/compose/ui/unit/e;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2<",
            "Landroidx/compose/ui/unit/t;",
            "Landroidx/compose/ui/unit/t;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private constructor <init>(JLandroidx/compose/ui/unit/e;Lkotlin/jvm/functions/Function2;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Landroidx/compose/ui/unit/e;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/ui/unit/t;",
            "-",
            "Landroidx/compose/ui/unit/t;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-wide p1, p0, Landroidx/compose/material/z9;->a:J

    .line 4
    iput-object p3, p0, Landroidx/compose/material/z9;->b:Landroidx/compose/ui/unit/e;

    .line 5
    iput-object p4, p0, Landroidx/compose/material/z9;->c:Lkotlin/jvm/functions/Function2;

    return-void
.end method

.method public synthetic constructor <init>(JLandroidx/compose/ui/unit/e;Lkotlin/jvm/functions/Function2;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p5, p5, 0x4

    if-eqz p5, :cond_0

    .line 6
    new-instance p4, Landroidx/compose/material/y9;

    invoke-direct {p4}, Ljava/lang/Object;-><init>()V

    .line 7
    :cond_0
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/compose/material/z9;-><init>(JLandroidx/compose/ui/unit/e;Lkotlin/jvm/functions/Function2;)V

    return-void
.end method

.method public synthetic constructor <init>(JLandroidx/compose/ui/unit/e;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/compose/material/z9;-><init>(JLandroidx/compose/ui/unit/e;Lkotlin/jvm/functions/Function2;)V

    return-void
.end method

.method public static b(Landroidx/compose/ui/unit/t;Landroidx/compose/ui/unit/t;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object p0
.end method

.method private static final c(Landroidx/compose/ui/unit/t;Landroidx/compose/ui/unit/t;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object p0
.end method

.method public static h(Landroidx/compose/material/z9;JLandroidx/compose/ui/unit/e;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Landroidx/compose/material/z9;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p6, p5, 0x1

    .line 3
    if-eqz p6, :cond_0

    .line 5
    iget-wide p1, p0, Landroidx/compose/material/z9;->a:J

    .line 7
    :cond_0
    and-int/lit8 p6, p5, 0x2

    .line 9
    if-eqz p6, :cond_1

    .line 11
    iget-object p3, p0, Landroidx/compose/material/z9;->b:Landroidx/compose/ui/unit/e;

    .line 13
    :cond_1
    and-int/lit8 p5, p5, 0x4

    .line 15
    if-eqz p5, :cond_2

    .line 17
    iget-object p4, p0, Landroidx/compose/material/z9;->c:Lkotlin/jvm/functions/Function2;

    .line 19
    :cond_2
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    new-instance p0, Landroidx/compose/material/z9;

    .line 24
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/compose/material/z9;-><init>(JLandroidx/compose/ui/unit/e;Lkotlin/jvm/functions/Function2;)V

    .line 27
    return-object p0
.end method


# virtual methods
.method public a(Landroidx/compose/ui/unit/t;JLandroidx/compose/ui/unit/x;J)J
    .locals 14
    .param p1    # Landroidx/compose/ui/unit/t;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/unit/x;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    move-object/from16 v0, p4

    .line 3
    iget-object v1, p0, Landroidx/compose/material/z9;->b:Landroidx/compose/ui/unit/e;

    .line 5
    invoke-static {}, Landroidx/compose/material/id;->x()F

    .line 8
    move-result v2

    .line 9
    invoke-interface {v1, v2}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 12
    move-result v1

    .line 13
    iget-object v2, p0, Landroidx/compose/material/z9;->b:Landroidx/compose/ui/unit/e;

    .line 15
    iget-wide v3, p0, Landroidx/compose/material/z9;->a:J

    .line 17
    invoke-static {v3, v4}, Landroidx/compose/ui/unit/k;->j(J)F

    .line 20
    move-result v3

    .line 21
    invoke-interface {v2, v3}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 24
    move-result v2

    .line 25
    sget-object v3, Landroidx/compose/ui/unit/x;->Ltr:Landroidx/compose/ui/unit/x;

    .line 27
    if-ne v0, v3, :cond_0

    .line 29
    const/4 v4, 0x1

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const/4 v4, -0x1

    .line 32
    :goto_0
    mul-int/2addr v2, v4

    .line 33
    iget-object v4, p0, Landroidx/compose/material/z9;->b:Landroidx/compose/ui/unit/e;

    .line 35
    iget-wide v5, p0, Landroidx/compose/material/z9;->a:J

    .line 37
    invoke-static {v5, v6}, Landroidx/compose/ui/unit/k;->l(J)F

    .line 40
    move-result v5

    .line 41
    invoke-interface {v4, v5}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 44
    move-result v4

    .line 45
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->t()I

    .line 48
    move-result v5

    .line 49
    add-int/2addr v5, v2

    .line 50
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->x()I

    .line 53
    move-result v6

    .line 54
    const/16 v7, 0x20

    .line 56
    shr-long v8, p5, v7

    .line 58
    long-to-int v8, v8

    .line 59
    sub-int/2addr v6, v8

    .line 60
    add-int/2addr v6, v2

    .line 61
    shr-long v9, p2, v7

    .line 63
    long-to-int v2, v9

    .line 64
    sub-int v9, v2, v8

    .line 66
    const/4 v10, 0x0

    .line 67
    if-ne v0, v3, :cond_2

    .line 69
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 72
    move-result-object v0

    .line 73
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 76
    move-result-object v3

    .line 77
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->t()I

    .line 80
    move-result v5

    .line 81
    if-ltz v5, :cond_1

    .line 83
    goto :goto_1

    .line 84
    :cond_1
    move v9, v10

    .line 85
    :goto_1
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 88
    move-result-object v5

    .line 89
    filled-new-array {v0, v3, v5}, [Ljava/lang/Integer;

    .line 92
    move-result-object v0

    .line 93
    invoke-static {v0}, Lkotlin/sequences/SequencesKt;->C([Ljava/lang/Object;)Lkotlin/sequences/Sequence;

    .line 96
    move-result-object v0

    .line 97
    goto :goto_2

    .line 98
    :cond_2
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 101
    move-result-object v0

    .line 102
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 105
    move-result-object v3

    .line 106
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->x()I

    .line 109
    move-result v5

    .line 110
    if-gt v5, v2, :cond_3

    .line 112
    move v9, v10

    .line 113
    :cond_3
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 116
    move-result-object v5

    .line 117
    filled-new-array {v0, v3, v5}, [Ljava/lang/Integer;

    .line 120
    move-result-object v0

    .line 121
    invoke-static {v0}, Lkotlin/sequences/SequencesKt;->C([Ljava/lang/Object;)Lkotlin/sequences/Sequence;

    .line 124
    move-result-object v0

    .line 125
    :goto_2
    invoke-interface {v0}, Lkotlin/sequences/Sequence;->iterator()Ljava/util/Iterator;

    .line 128
    move-result-object v0

    .line 129
    :cond_4
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 132
    move-result v3

    .line 133
    const/4 v5, 0x0

    .line 134
    if-eqz v3, :cond_5

    .line 136
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 139
    move-result-object v3

    .line 140
    move-object v9, v3

    .line 141
    check-cast v9, Ljava/lang/Number;

    .line 143
    invoke-virtual {v9}, Ljava/lang/Number;->intValue()I

    .line 146
    move-result v9

    .line 147
    if-ltz v9, :cond_4

    .line 149
    add-int/2addr v9, v8

    .line 150
    if-gt v9, v2, :cond_4

    .line 152
    goto :goto_3

    .line 153
    :cond_5
    move-object v3, v5

    .line 154
    :goto_3
    check-cast v3, Ljava/lang/Integer;

    .line 156
    if-eqz v3, :cond_6

    .line 158
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 161
    move-result v6

    .line 162
    :cond_6
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->j()I

    .line 165
    move-result v0

    .line 166
    add-int/2addr v0, v4

    .line 167
    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    .line 170
    move-result v0

    .line 171
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->B()I

    .line 174
    move-result v2

    .line 175
    const-wide v9, 0xffffffffL

    .line 180
    and-long v11, p5, v9

    .line 182
    long-to-int v3, v11

    .line 183
    sub-int/2addr v2, v3

    .line 184
    add-int/2addr v2, v4

    .line 185
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->B()I

    .line 188
    move-result v11

    .line 189
    div-int/lit8 v12, v3, 0x2

    .line 191
    sub-int/2addr v11, v12

    .line 192
    add-int/2addr v11, v4

    .line 193
    and-long v12, p2, v9

    .line 195
    long-to-int v4, v12

    .line 196
    sub-int v12, v4, v3

    .line 198
    sub-int/2addr v12, v1

    .line 199
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 202
    move-result-object v0

    .line 203
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 206
    move-result-object v13

    .line 207
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 210
    move-result-object v11

    .line 211
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 214
    move-result-object v12

    .line 215
    filled-new-array {v0, v13, v11, v12}, [Ljava/lang/Integer;

    .line 218
    move-result-object v0

    .line 219
    invoke-static {v0}, Lkotlin/sequences/SequencesKt;->C([Ljava/lang/Object;)Lkotlin/sequences/Sequence;

    .line 222
    move-result-object v0

    .line 223
    invoke-interface {v0}, Lkotlin/sequences/Sequence;->iterator()Ljava/util/Iterator;

    .line 226
    move-result-object v0

    .line 227
    :cond_7
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 230
    move-result v11

    .line 231
    if-eqz v11, :cond_8

    .line 233
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 236
    move-result-object v11

    .line 237
    move-object v12, v11

    .line 238
    check-cast v12, Ljava/lang/Number;

    .line 240
    invoke-virtual {v12}, Ljava/lang/Number;->intValue()I

    .line 243
    move-result v12

    .line 244
    if-lt v12, v1, :cond_7

    .line 246
    add-int/2addr v12, v3

    .line 247
    sub-int v13, v4, v1

    .line 249
    if-gt v12, v13, :cond_7

    .line 251
    move-object v5, v11

    .line 252
    :cond_8
    check-cast v5, Ljava/lang/Integer;

    .line 254
    if-eqz v5, :cond_9

    .line 256
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 259
    move-result v2

    .line 260
    :cond_9
    iget-object v0, p0, Landroidx/compose/material/z9;->c:Lkotlin/jvm/functions/Function2;

    .line 262
    new-instance v1, Landroidx/compose/ui/unit/t;

    .line 264
    add-int/2addr v8, v6

    .line 265
    add-int/2addr v3, v2

    .line 266
    invoke-direct {v1, v6, v2, v8, v3}, Landroidx/compose/ui/unit/t;-><init>(IIII)V

    .line 269
    invoke-interface {v0, p1, v1}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 272
    int-to-long v0, v6

    .line 273
    shl-long/2addr v0, v7

    .line 274
    int-to-long v2, v2

    .line 275
    and-long/2addr v2, v9

    .line 276
    or-long/2addr v0, v2

    .line 277
    return-wide v0
.end method

.method public final d()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/material/z9;->a:J

    .line 3
    return-wide v0
.end method

.method public final e()Landroidx/compose/ui/unit/e;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/z9;->b:Landroidx/compose/ui/unit/e;

    .line 3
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
    instance-of v1, p1, Landroidx/compose/material/z9;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Landroidx/compose/material/z9;

    .line 13
    iget-wide v3, p0, Landroidx/compose/material/z9;->a:J

    .line 15
    iget-wide v5, p1, Landroidx/compose/material/z9;->a:J

    .line 17
    invoke-static {v3, v4, v5, v6}, Landroidx/compose/ui/unit/k;->h(JJ)Z

    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_2

    .line 23
    return v2

    .line 24
    :cond_2
    iget-object v1, p0, Landroidx/compose/material/z9;->b:Landroidx/compose/ui/unit/e;

    .line 26
    iget-object v3, p1, Landroidx/compose/material/z9;->b:Landroidx/compose/ui/unit/e;

    .line 28
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 31
    move-result v1

    .line 32
    if-nez v1, :cond_3

    .line 34
    return v2

    .line 35
    :cond_3
    iget-object v1, p0, Landroidx/compose/material/z9;->c:Lkotlin/jvm/functions/Function2;

    .line 37
    iget-object p1, p1, Landroidx/compose/material/z9;->c:Lkotlin/jvm/functions/Function2;

    .line 39
    invoke-static {v1, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 42
    move-result p1

    .line 43
    if-nez p1, :cond_4

    .line 45
    return v2

    .line 46
    :cond_4
    return v0
.end method

.method public final f()Lkotlin/jvm/functions/Function2;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function2<",
            "Landroidx/compose/ui/unit/t;",
            "Landroidx/compose/ui/unit/t;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/z9;->c:Lkotlin/jvm/functions/Function2;

    .line 3
    return-object v0
.end method

.method public final g(JLandroidx/compose/ui/unit/e;Lkotlin/jvm/functions/Function2;)Landroidx/compose/material/z9;
    .locals 1
    .param p3    # Landroidx/compose/ui/unit/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Landroidx/compose/ui/unit/e;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/ui/unit/t;",
            "-",
            "Landroidx/compose/ui/unit/t;",
            "Lkotlin/Unit;",
            ">;)",
            "Landroidx/compose/material/z9;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material/z9;

    .line 3
    invoke-direct {v0, p1, p2, p3, p4}, Landroidx/compose/material/z9;-><init>(JLandroidx/compose/ui/unit/e;Lkotlin/jvm/functions/Function2;)V

    .line 6
    return-object v0
.end method

.method public hashCode()I
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/material/z9;->a:J

    .line 3
    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x1f

    .line 9
    iget-object v1, p0, Landroidx/compose/material/z9;->b:Landroidx/compose/ui/unit/e;

    .line 11
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 14
    move-result v1

    .line 15
    add-int/2addr v1, v0

    .line 16
    mul-int/lit8 v1, v1, 0x1f

    .line 18
    iget-object v0, p0, Landroidx/compose/material/z9;->c:Lkotlin/jvm/functions/Function2;

    .line 20
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 23
    move-result v0

    .line 24
    add-int/2addr v0, v1

    .line 25
    return v0
.end method

.method public final i()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/material/z9;->a:J

    .line 3
    return-wide v0
.end method

.method public final j()Landroidx/compose/ui/unit/e;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/z9;->b:Landroidx/compose/ui/unit/e;

    .line 3
    return-object v0
.end method

.method public final k()Lkotlin/jvm/functions/Function2;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function2<",
            "Landroidx/compose/ui/unit/t;",
            "Landroidx/compose/ui/unit/t;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/z9;->c:Lkotlin/jvm/functions/Function2;

    .line 3
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "DropdownMenuPositionProvider(contentOffset="

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget-wide v1, p0, Landroidx/compose/material/z9;->a:J

    .line 10
    invoke-static {v1, v2}, Landroidx/compose/ui/unit/k;->q(J)Ljava/lang/String;

    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 17
    const-string v1, ", density="

    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    iget-object v1, p0, Landroidx/compose/material/z9;->b:Landroidx/compose/ui/unit/e;

    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 27
    const-string v1, ", onPositionCalculated="

    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    iget-object v1, p0, Landroidx/compose/material/z9;->c:Lkotlin/jvm/functions/Function2;

    .line 34
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 37
    const/16 v1, 0x29

    .line 39
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 42
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    move-result-object v0

    .line 46
    return-object v0
.end method
