.class public final Landroidx/compose/foundation/text/input/internal/h7;
.super Ljava/lang/Object;
.source "TextStyleBuffer.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTextStyleBuffer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextStyleBuffer.kt\nandroidx/compose/foundation/text/input/internal/TextStyleBuffer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 IntIntervalTree.kt\nandroidx/compose/foundation/text/input/internal/IntIntervalTree\n+ 4 IntList.kt\nandroidx/collection/IntList\n*L\n1#1,346:1\n1#2:347\n466#3,2:348\n396#3,20:350\n468#3,10:370\n419#3,21:380\n482#3:401\n483#3,3:408\n466#3,2:411\n396#3,20:413\n468#3,10:433\n419#3,21:443\n482#3:464\n483#3,3:471\n466#3,2:474\n396#3,20:476\n468#3,10:496\n419#3,21:506\n482#3:527\n483#3,3:534\n466#3,2:537\n396#3,20:539\n468#3,10:559\n419#3,21:569\n482#3:590\n483#3,3:597\n466#3,2:600\n396#3,20:602\n468#3,10:622\n419#3,21:632\n482#3:653\n483#3,3:660\n237#4,6:402\n237#4,6:465\n237#4,6:528\n237#4,6:591\n237#4,6:654\n*S KotlinDebug\n*F\n+ 1 TextStyleBuffer.kt\nandroidx/compose/foundation/text/input/internal/TextStyleBuffer\n*L\n258#1:348,2\n258#1:350,20\n258#1:370,10\n258#1:380,21\n258#1:401\n258#1:408,3\n273#1:411,2\n273#1:413,20\n273#1:433,10\n273#1:443,21\n273#1:464\n273#1:471,3\n292#1:474,2\n292#1:476,20\n292#1:496,10\n292#1:506,21\n292#1:527\n292#1:534,3\n306#1:537,2\n306#1:539,20\n306#1:559,10\n306#1:569,21\n306#1:590\n306#1:597,3\n322#1:600,2\n322#1:602,20\n322#1:622,10\n322#1:632,21\n322#1:653\n322#1:660,3\n258#1:402,6\n273#1:465,6\n292#1:528,6\n306#1:591,6\n322#1:654,6\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0006\n\u0002\u0010\u0002\n\u0002\u0008\u000b\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u000f\n\u0002\u0018\u0002\n\u0002\u0008\u000e\u0008\u0001\u0018\u0000*\u0004\u0008\u0000\u0010\u00012\u00020\u0002B\u0019\u0012\u0010\u0008\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0000\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0017\u0010\u0008\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\n\u0010\tJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000c\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u0014\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0012J\u0017\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0012J%\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000c\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ)\u0010\u001e\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\u001d0\u001c2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000c\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u0019\u0010 \u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\u001d0\u001c\u00a2\u0006\u0004\u0008 \u0010!J%\u0010\"\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000c\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\"\u0010\u001bJ%\u0010$\u001a\u00020\u00192\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000c\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u0006\u00a2\u0006\u0004\u0008$\u0010%J\r\u0010&\u001a\u00020\r\u00a2\u0006\u0004\u0008&\u0010\'J\u001a\u0010)\u001a\u00020\u00192\u0008\u0010(\u001a\u0004\u0018\u00010\u0002H\u0096\u0002\u00a2\u0006\u0004\u0008)\u0010*J\u000f\u0010+\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008+\u0010,R\u001a\u00100\u001a\u0008\u0012\u0004\u0012\u00028\u00000-8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008.\u0010/R\"\u00105\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u00081\u00102\u001a\u0004\u00083\u0010,\"\u0004\u00084\u0010\u0012R\"\u00108\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001a\u00102\u001a\u0004\u00086\u0010,\"\u0004\u00087\u0010\u0012R\u0014\u0010:\u001a\u00020\u00068BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u00089\u0010,\u00a8\u0006;"
    }
    d2 = {
        "Landroidx/compose/foundation/text/input/internal/h7;",
        "T",
        "",
        "source",
        "<init>",
        "(Landroidx/compose/foundation/text/input/internal/h7;)V",
        "",
        "index",
        "s",
        "(I)I",
        "i",
        "start",
        "end",
        "",
        "g",
        "(II)V",
        "count",
        "q",
        "(I)V",
        "r",
        "f",
        "e",
        "requiredSize",
        "h",
        "style",
        "",
        "c",
        "(Ljava/lang/Object;II)Z",
        "",
        "Landroidx/compose/ui/text/f$e;",
        "o",
        "(II)Ljava/util/List;",
        "j",
        "()Ljava/util/List;",
        "t",
        "newLength",
        "u",
        "(III)Z",
        "d",
        "()V",
        "other",
        "equals",
        "(Ljava/lang/Object;)Z",
        "hashCode",
        "()I",
        "Landroidx/compose/foundation/text/input/internal/w3;",
        "a",
        "Landroidx/compose/foundation/text/input/internal/w3;",
        "intervalTree",
        "b",
        "I",
        "n",
        "w",
        "gapStart",
        "l",
        "v",
        "gapEnd",
        "m",
        "gapLength",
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
        "SMAP\nTextStyleBuffer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextStyleBuffer.kt\nandroidx/compose/foundation/text/input/internal/TextStyleBuffer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 IntIntervalTree.kt\nandroidx/compose/foundation/text/input/internal/IntIntervalTree\n+ 4 IntList.kt\nandroidx/collection/IntList\n*L\n1#1,346:1\n1#2:347\n466#3,2:348\n396#3,20:350\n468#3,10:370\n419#3,21:380\n482#3:401\n483#3,3:408\n466#3,2:411\n396#3,20:413\n468#3,10:433\n419#3,21:443\n482#3:464\n483#3,3:471\n466#3,2:474\n396#3,20:476\n468#3,10:496\n419#3,21:506\n482#3:527\n483#3,3:534\n466#3,2:537\n396#3,20:539\n468#3,10:559\n419#3,21:569\n482#3:590\n483#3,3:597\n466#3,2:600\n396#3,20:602\n468#3,10:622\n419#3,21:632\n482#3:653\n483#3,3:660\n237#4,6:402\n237#4,6:465\n237#4,6:528\n237#4,6:591\n237#4,6:654\n*S KotlinDebug\n*F\n+ 1 TextStyleBuffer.kt\nandroidx/compose/foundation/text/input/internal/TextStyleBuffer\n*L\n258#1:348,2\n258#1:350,20\n258#1:370,10\n258#1:380,21\n258#1:401\n258#1:408,3\n273#1:411,2\n273#1:413,20\n273#1:433,10\n273#1:443,21\n273#1:464\n273#1:471,3\n292#1:474,2\n292#1:476,20\n292#1:496,10\n292#1:506,21\n292#1:527\n292#1:534,3\n306#1:537,2\n306#1:539,20\n306#1:559,10\n306#1:569,21\n306#1:590\n306#1:597,3\n322#1:600,2\n322#1:602,20\n322#1:622,10\n322#1:632,21\n322#1:653\n322#1:660,3\n258#1:402,6\n273#1:465,6\n292#1:528,6\n306#1:591,6\n322#1:654,6\n*E\n"
    }
.end annotation


# static fields
.field public static final d:I = 0x8


# instance fields
.field private final a:Landroidx/compose/foundation/text/input/internal/w3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/foundation/text/input/internal/w3<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private b:I

.field private c:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-direct {p0, v0, v1, v0}, Landroidx/compose/foundation/text/input/internal/h7;-><init>(Landroidx/compose/foundation/text/input/internal/h7;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroidx/compose/foundation/text/input/internal/h7;)V
    .locals 3
    .param p1    # Landroidx/compose/foundation/text/input/internal/h7;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/text/input/internal/h7<",
            "TT;>;)V"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Landroidx/compose/foundation/text/input/internal/w3;

    if-eqz p1, :cond_0

    iget-object v1, p1, Landroidx/compose/foundation/text/input/internal/h7;->a:Landroidx/compose/foundation/text/input/internal/w3;

    invoke-direct {v0, v1}, Landroidx/compose/foundation/text/input/internal/w3;-><init>(Landroidx/compose/foundation/text/input/internal/w3;)V

    goto :goto_0

    :cond_0
    const/4 v1, 0x1

    const/4 v2, 0x0

    invoke-direct {v0, v2, v1, v2}, Landroidx/compose/foundation/text/input/internal/w3;-><init>(Landroidx/compose/foundation/text/input/internal/w3;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    :goto_0
    iput-object v0, p0, Landroidx/compose/foundation/text/input/internal/h7;->a:Landroidx/compose/foundation/text/input/internal/w3;

    if-eqz p1, :cond_1

    .line 4
    iget v0, p1, Landroidx/compose/foundation/text/input/internal/h7;->b:I

    iput v0, p0, Landroidx/compose/foundation/text/input/internal/h7;->b:I

    .line 5
    iget p1, p1, Landroidx/compose/foundation/text/input/internal/h7;->c:I

    iput p1, p0, Landroidx/compose/foundation/text/input/internal/h7;->c:I

    return-void

    :cond_1
    const/4 p1, 0x0

    .line 6
    iput p1, p0, Landroidx/compose/foundation/text/input/internal/h7;->b:I

    const/16 p1, 0x3e8

    .line 7
    iput p1, p0, Landroidx/compose/foundation/text/input/internal/h7;->c:I

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/compose/foundation/text/input/internal/h7;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    const/4 p1, 0x0

    .line 8
    :cond_0
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/input/internal/h7;-><init>(Landroidx/compose/foundation/text/input/internal/h7;)V

    return-void
.end method

.method public static synthetic a(Ljava/util/List;Landroidx/compose/foundation/text/input/internal/h7;Ljava/lang/Object;II)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/text/input/internal/h7;->p(Ljava/util/List;Landroidx/compose/foundation/text/input/internal/h7;Ljava/lang/Object;II)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Ljava/util/List;Landroidx/compose/foundation/text/input/internal/h7;Ljava/lang/Object;II)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/text/input/internal/h7;->k(Ljava/util/List;Landroidx/compose/foundation/text/input/internal/h7;Ljava/lang/Object;II)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final e(I)V
    .locals 11

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    return-void

    .line 4
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/h7;->a:Landroidx/compose/foundation/text/input/internal/w3;

    .line 6
    iget v1, p0, Landroidx/compose/foundation/text/input/internal/h7;->c:I

    .line 8
    add-int v2, v1, p1

    .line 10
    invoke-static {v0}, Landroidx/compose/foundation/text/input/internal/w3;->d(Landroidx/compose/foundation/text/input/internal/w3;)Landroidx/collection/y1;

    .line 13
    move-result-object v3

    .line 14
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/w3;->C()I

    .line 17
    move-result v4

    .line 18
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/w3;->F()I

    .line 21
    move-result v5

    .line 22
    const/4 v6, 0x0

    .line 23
    if-ne v4, v5, :cond_1

    .line 25
    goto/16 :goto_5

    .line 27
    :cond_1
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/w3;->C()I

    .line 30
    move-result v4

    .line 31
    invoke-virtual {v0, v4}, Landroidx/compose/foundation/text/input/internal/w3;->y(I)I

    .line 34
    move-result v4

    .line 35
    if-lt v4, v1, :cond_12

    .line 37
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/w3;->C()I

    .line 40
    move-result v4

    .line 41
    invoke-virtual {v0, v4}, Landroidx/compose/foundation/text/input/internal/w3;->z(I)I

    .line 44
    move-result v4

    .line 45
    if-le v4, v2, :cond_2

    .line 47
    goto/16 :goto_5

    .line 49
    :cond_2
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/w3;->C()I

    .line 52
    move-result v4

    .line 53
    :goto_0
    move v5, v6

    .line 54
    :goto_1
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/w3;->F()I

    .line 57
    move-result v7

    .line 58
    if-ne v4, v7, :cond_3

    .line 60
    goto/16 :goto_5

    .line 62
    :cond_3
    const/4 v7, 0x1

    .line 63
    if-eqz v5, :cond_f

    .line 65
    const/4 v8, 0x2

    .line 66
    if-eq v5, v7, :cond_7

    .line 68
    if-eq v5, v8, :cond_4

    .line 70
    goto :goto_1

    .line 71
    :cond_4
    invoke-virtual {v0, v4}, Landroidx/compose/foundation/text/input/internal/w3;->A(I)I

    .line 74
    move-result v9

    .line 75
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/w3;->F()I

    .line 78
    move-result v10

    .line 79
    if-ne v9, v10, :cond_5

    .line 81
    goto :goto_2

    .line 82
    :cond_5
    invoke-virtual {v0, v4}, Landroidx/compose/foundation/text/input/internal/w3;->A(I)I

    .line 85
    move-result v5

    .line 86
    invoke-virtual {v0, v5}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 89
    move-result v5

    .line 90
    if-ne v4, v5, :cond_6

    .line 92
    move v5, v7

    .line 93
    goto :goto_2

    .line 94
    :cond_6
    move v5, v8

    .line 95
    :goto_2
    invoke-virtual {v0, v4}, Landroidx/compose/foundation/text/input/internal/w3;->A(I)I

    .line 98
    move-result v4

    .line 99
    goto :goto_1

    .line 100
    :cond_7
    invoke-virtual {v0, v4}, Landroidx/compose/foundation/text/input/internal/w3;->D(I)I

    .line 103
    move-result v5

    .line 104
    iget v7, p0, Landroidx/compose/foundation/text/input/internal/h7;->c:I

    .line 106
    add-int v9, v7, p1

    .line 108
    if-ge v5, v9, :cond_8

    .line 110
    if-gt v7, v5, :cond_8

    .line 112
    add-int v5, v7, p1

    .line 114
    :cond_8
    invoke-virtual {v0, v4, v5}, Landroidx/compose/foundation/text/input/internal/w3;->c0(II)V

    .line 117
    invoke-virtual {v0, v4}, Landroidx/compose/foundation/text/input/internal/w3;->v(I)I

    .line 120
    move-result v5

    .line 121
    iget v7, p0, Landroidx/compose/foundation/text/input/internal/h7;->c:I

    .line 123
    add-int v9, v7, p1

    .line 125
    if-ge v5, v9, :cond_9

    .line 127
    if-gt v7, v5, :cond_9

    .line 129
    add-int v5, v7, p1

    .line 131
    :cond_9
    invoke-virtual {v0, v4, v5}, Landroidx/compose/foundation/text/input/internal/w3;->V(II)V

    .line 134
    invoke-virtual {v0, v4}, Landroidx/compose/foundation/text/input/internal/w3;->z(I)I

    .line 137
    move-result v5

    .line 138
    iget v7, p0, Landroidx/compose/foundation/text/input/internal/h7;->c:I

    .line 140
    add-int v9, v7, p1

    .line 142
    if-ge v5, v9, :cond_a

    .line 144
    if-gt v7, v5, :cond_a

    .line 146
    add-int v5, v7, p1

    .line 148
    :cond_a
    invoke-virtual {v0, v4, v5}, Landroidx/compose/foundation/text/input/internal/w3;->Y(II)V

    .line 151
    invoke-virtual {v0, v4}, Landroidx/compose/foundation/text/input/internal/w3;->y(I)I

    .line 154
    move-result v5

    .line 155
    iget v7, p0, Landroidx/compose/foundation/text/input/internal/h7;->c:I

    .line 157
    add-int v9, v7, p1

    .line 159
    if-ge v5, v9, :cond_b

    .line 161
    if-gt v7, v5, :cond_b

    .line 163
    add-int v5, v7, p1

    .line 165
    :cond_b
    invoke-virtual {v0, v4, v5}, Landroidx/compose/foundation/text/input/internal/w3;->X(II)V

    .line 168
    invoke-virtual {v0, v4}, Landroidx/compose/foundation/text/input/internal/w3;->v(I)I

    .line 171
    move-result v5

    .line 172
    invoke-virtual {v0, v4}, Landroidx/compose/foundation/text/input/internal/w3;->D(I)I

    .line 175
    move-result v7

    .line 176
    if-gt v5, v7, :cond_c

    .line 178
    invoke-virtual {v3, v4}, Landroidx/collection/y1;->b0(I)Z

    .line 181
    :cond_c
    invoke-virtual {v0, v4}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 184
    move-result v5

    .line 185
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/w3;->F()I

    .line 188
    move-result v7

    .line 189
    if-ne v5, v7, :cond_d

    .line 191
    goto :goto_3

    .line 192
    :cond_d
    invoke-virtual {v0, v4}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 195
    move-result v5

    .line 196
    invoke-virtual {v0, v5}, Landroidx/compose/foundation/text/input/internal/w3;->y(I)I

    .line 199
    move-result v5

    .line 200
    if-lt v5, v1, :cond_e

    .line 202
    invoke-virtual {v0, v4}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 205
    move-result v5

    .line 206
    invoke-virtual {v0, v5}, Landroidx/compose/foundation/text/input/internal/w3;->z(I)I

    .line 209
    move-result v5

    .line 210
    if-gt v5, v2, :cond_e

    .line 212
    invoke-virtual {v0, v4}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 215
    move-result v4

    .line 216
    goto/16 :goto_0

    .line 218
    :cond_e
    :goto_3
    move v5, v8

    .line 219
    goto/16 :goto_1

    .line 221
    :cond_f
    invoke-virtual {v0, v4}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 224
    move-result v5

    .line 225
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/w3;->F()I

    .line 228
    move-result v8

    .line 229
    if-ne v5, v8, :cond_10

    .line 231
    goto :goto_4

    .line 232
    :cond_10
    invoke-virtual {v0, v4}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 235
    move-result v5

    .line 236
    invoke-virtual {v0, v5}, Landroidx/compose/foundation/text/input/internal/w3;->y(I)I

    .line 239
    move-result v5

    .line 240
    if-lt v5, v1, :cond_11

    .line 242
    invoke-virtual {v0, v4}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 245
    move-result v4

    .line 246
    goto/16 :goto_0

    .line 248
    :cond_11
    :goto_4
    move v5, v7

    .line 249
    goto/16 :goto_1

    .line 251
    :cond_12
    :goto_5
    iget-object v1, v3, Landroidx/collection/m0;->a:[I

    .line 253
    iget v2, v3, Landroidx/collection/m0;->b:I

    .line 255
    move v4, v6

    .line 256
    :goto_6
    if-ge v4, v2, :cond_13

    .line 258
    aget v5, v1, v4

    .line 260
    invoke-static {v0, v5, v6}, Landroidx/compose/foundation/text/input/internal/w3;->e(Landroidx/compose/foundation/text/input/internal/w3;IZ)V

    .line 263
    add-int/lit8 v4, v4, 0x1

    .line 265
    goto :goto_6

    .line 266
    :cond_13
    iput v6, v3, Landroidx/collection/m0;->b:I

    .line 268
    invoke-static {v0}, Landroidx/compose/foundation/text/input/internal/w3;->c(Landroidx/compose/foundation/text/input/internal/w3;)V

    .line 271
    iget v0, p0, Landroidx/compose/foundation/text/input/internal/h7;->c:I

    .line 273
    add-int/2addr v0, p1

    .line 274
    iput v0, p0, Landroidx/compose/foundation/text/input/internal/h7;->c:I

    .line 276
    return-void
.end method

.method private final f(I)V
    .locals 11

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    return-void

    .line 4
    :cond_0
    iget v0, p0, Landroidx/compose/foundation/text/input/internal/h7;->b:I

    .line 6
    sub-int v1, v0, p1

    .line 8
    iget-object v2, p0, Landroidx/compose/foundation/text/input/internal/h7;->a:Landroidx/compose/foundation/text/input/internal/w3;

    .line 10
    invoke-static {v2}, Landroidx/compose/foundation/text/input/internal/w3;->d(Landroidx/compose/foundation/text/input/internal/w3;)Landroidx/collection/y1;

    .line 13
    move-result-object v3

    .line 14
    invoke-virtual {v2}, Landroidx/compose/foundation/text/input/internal/w3;->C()I

    .line 17
    move-result v4

    .line 18
    invoke-virtual {v2}, Landroidx/compose/foundation/text/input/internal/w3;->F()I

    .line 21
    move-result v5

    .line 22
    const/4 v6, 0x0

    .line 23
    if-ne v4, v5, :cond_1

    .line 25
    goto/16 :goto_5

    .line 27
    :cond_1
    invoke-virtual {v2}, Landroidx/compose/foundation/text/input/internal/w3;->C()I

    .line 30
    move-result v4

    .line 31
    invoke-virtual {v2, v4}, Landroidx/compose/foundation/text/input/internal/w3;->y(I)I

    .line 34
    move-result v4

    .line 35
    if-lt v4, v1, :cond_12

    .line 37
    invoke-virtual {v2}, Landroidx/compose/foundation/text/input/internal/w3;->C()I

    .line 40
    move-result v4

    .line 41
    invoke-virtual {v2, v4}, Landroidx/compose/foundation/text/input/internal/w3;->z(I)I

    .line 44
    move-result v4

    .line 45
    if-le v4, v0, :cond_2

    .line 47
    goto/16 :goto_5

    .line 49
    :cond_2
    invoke-virtual {v2}, Landroidx/compose/foundation/text/input/internal/w3;->C()I

    .line 52
    move-result v4

    .line 53
    :goto_0
    move v5, v6

    .line 54
    :goto_1
    invoke-virtual {v2}, Landroidx/compose/foundation/text/input/internal/w3;->F()I

    .line 57
    move-result v7

    .line 58
    if-ne v4, v7, :cond_3

    .line 60
    goto/16 :goto_5

    .line 62
    :cond_3
    const/4 v7, 0x1

    .line 63
    if-eqz v5, :cond_f

    .line 65
    const/4 v8, 0x2

    .line 66
    if-eq v5, v7, :cond_7

    .line 68
    if-eq v5, v8, :cond_4

    .line 70
    goto :goto_1

    .line 71
    :cond_4
    invoke-virtual {v2, v4}, Landroidx/compose/foundation/text/input/internal/w3;->A(I)I

    .line 74
    move-result v9

    .line 75
    invoke-virtual {v2}, Landroidx/compose/foundation/text/input/internal/w3;->F()I

    .line 78
    move-result v10

    .line 79
    if-ne v9, v10, :cond_5

    .line 81
    goto :goto_2

    .line 82
    :cond_5
    invoke-virtual {v2, v4}, Landroidx/compose/foundation/text/input/internal/w3;->A(I)I

    .line 85
    move-result v5

    .line 86
    invoke-virtual {v2, v5}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 89
    move-result v5

    .line 90
    if-ne v4, v5, :cond_6

    .line 92
    move v5, v7

    .line 93
    goto :goto_2

    .line 94
    :cond_6
    move v5, v8

    .line 95
    :goto_2
    invoke-virtual {v2, v4}, Landroidx/compose/foundation/text/input/internal/w3;->A(I)I

    .line 98
    move-result v4

    .line 99
    goto :goto_1

    .line 100
    :cond_7
    invoke-virtual {v2, v4}, Landroidx/compose/foundation/text/input/internal/w3;->D(I)I

    .line 103
    move-result v5

    .line 104
    if-gt v1, v5, :cond_8

    .line 106
    iget v7, p0, Landroidx/compose/foundation/text/input/internal/h7;->b:I

    .line 108
    if-ge v5, v7, :cond_8

    .line 110
    iget v5, p0, Landroidx/compose/foundation/text/input/internal/h7;->c:I

    .line 112
    :cond_8
    invoke-virtual {v2, v4, v5}, Landroidx/compose/foundation/text/input/internal/w3;->c0(II)V

    .line 115
    invoke-virtual {v2, v4}, Landroidx/compose/foundation/text/input/internal/w3;->v(I)I

    .line 118
    move-result v5

    .line 119
    if-gt v1, v5, :cond_9

    .line 121
    iget v7, p0, Landroidx/compose/foundation/text/input/internal/h7;->b:I

    .line 123
    if-ge v5, v7, :cond_9

    .line 125
    iget v5, p0, Landroidx/compose/foundation/text/input/internal/h7;->c:I

    .line 127
    :cond_9
    invoke-virtual {v2, v4, v5}, Landroidx/compose/foundation/text/input/internal/w3;->V(II)V

    .line 130
    invoke-virtual {v2, v4}, Landroidx/compose/foundation/text/input/internal/w3;->z(I)I

    .line 133
    move-result v5

    .line 134
    if-gt v1, v5, :cond_a

    .line 136
    iget v7, p0, Landroidx/compose/foundation/text/input/internal/h7;->b:I

    .line 138
    if-ge v5, v7, :cond_a

    .line 140
    iget v5, p0, Landroidx/compose/foundation/text/input/internal/h7;->c:I

    .line 142
    :cond_a
    invoke-virtual {v2, v4, v5}, Landroidx/compose/foundation/text/input/internal/w3;->Y(II)V

    .line 145
    invoke-virtual {v2, v4}, Landroidx/compose/foundation/text/input/internal/w3;->y(I)I

    .line 148
    move-result v5

    .line 149
    if-gt v1, v5, :cond_b

    .line 151
    iget v7, p0, Landroidx/compose/foundation/text/input/internal/h7;->b:I

    .line 153
    if-ge v5, v7, :cond_b

    .line 155
    iget v5, p0, Landroidx/compose/foundation/text/input/internal/h7;->c:I

    .line 157
    :cond_b
    invoke-virtual {v2, v4, v5}, Landroidx/compose/foundation/text/input/internal/w3;->X(II)V

    .line 160
    invoke-virtual {v2, v4}, Landroidx/compose/foundation/text/input/internal/w3;->v(I)I

    .line 163
    move-result v5

    .line 164
    invoke-virtual {v2, v4}, Landroidx/compose/foundation/text/input/internal/w3;->D(I)I

    .line 167
    move-result v7

    .line 168
    if-gt v5, v7, :cond_c

    .line 170
    invoke-virtual {v3, v4}, Landroidx/collection/y1;->b0(I)Z

    .line 173
    :cond_c
    invoke-virtual {v2, v4}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 176
    move-result v5

    .line 177
    invoke-virtual {v2}, Landroidx/compose/foundation/text/input/internal/w3;->F()I

    .line 180
    move-result v7

    .line 181
    if-ne v5, v7, :cond_d

    .line 183
    goto :goto_3

    .line 184
    :cond_d
    invoke-virtual {v2, v4}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 187
    move-result v5

    .line 188
    invoke-virtual {v2, v5}, Landroidx/compose/foundation/text/input/internal/w3;->y(I)I

    .line 191
    move-result v5

    .line 192
    if-lt v5, v1, :cond_e

    .line 194
    invoke-virtual {v2, v4}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 197
    move-result v5

    .line 198
    invoke-virtual {v2, v5}, Landroidx/compose/foundation/text/input/internal/w3;->z(I)I

    .line 201
    move-result v5

    .line 202
    if-gt v5, v0, :cond_e

    .line 204
    invoke-virtual {v2, v4}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 207
    move-result v4

    .line 208
    goto/16 :goto_0

    .line 210
    :cond_e
    :goto_3
    move v5, v8

    .line 211
    goto/16 :goto_1

    .line 213
    :cond_f
    invoke-virtual {v2, v4}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 216
    move-result v5

    .line 217
    invoke-virtual {v2}, Landroidx/compose/foundation/text/input/internal/w3;->F()I

    .line 220
    move-result v8

    .line 221
    if-ne v5, v8, :cond_10

    .line 223
    goto :goto_4

    .line 224
    :cond_10
    invoke-virtual {v2, v4}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 227
    move-result v5

    .line 228
    invoke-virtual {v2, v5}, Landroidx/compose/foundation/text/input/internal/w3;->y(I)I

    .line 231
    move-result v5

    .line 232
    if-lt v5, v1, :cond_11

    .line 234
    invoke-virtual {v2, v4}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 237
    move-result v4

    .line 238
    goto/16 :goto_0

    .line 240
    :cond_11
    :goto_4
    move v5, v7

    .line 241
    goto/16 :goto_1

    .line 243
    :cond_12
    :goto_5
    iget-object v0, v3, Landroidx/collection/m0;->a:[I

    .line 245
    iget v1, v3, Landroidx/collection/m0;->b:I

    .line 247
    move v4, v6

    .line 248
    :goto_6
    if-ge v4, v1, :cond_13

    .line 250
    aget v5, v0, v4

    .line 252
    invoke-static {v2, v5, v6}, Landroidx/compose/foundation/text/input/internal/w3;->e(Landroidx/compose/foundation/text/input/internal/w3;IZ)V

    .line 255
    add-int/lit8 v4, v4, 0x1

    .line 257
    goto :goto_6

    .line 258
    :cond_13
    iput v6, v3, Landroidx/collection/m0;->b:I

    .line 260
    invoke-static {v2}, Landroidx/compose/foundation/text/input/internal/w3;->c(Landroidx/compose/foundation/text/input/internal/w3;)V

    .line 263
    iget v0, p0, Landroidx/compose/foundation/text/input/internal/h7;->b:I

    .line 265
    sub-int/2addr v0, p1

    .line 266
    iput v0, p0, Landroidx/compose/foundation/text/input/internal/h7;->b:I

    .line 268
    return-void
.end method

.method private final g(II)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/text/input/internal/h7;->b:I

    .line 3
    if-ge p1, v0, :cond_0

    .line 5
    if-gt p2, v0, :cond_0

    .line 7
    sub-int/2addr v0, p2

    .line 8
    invoke-direct {p0, v0}, Landroidx/compose/foundation/text/input/internal/h7;->q(I)V

    .line 11
    sub-int/2addr p2, p1

    .line 12
    invoke-direct {p0, p2}, Landroidx/compose/foundation/text/input/internal/h7;->f(I)V

    .line 15
    return-void

    .line 16
    :cond_0
    if-ge p1, v0, :cond_1

    .line 18
    if-lt p2, v0, :cond_1

    .line 20
    sub-int p1, v0, p1

    .line 22
    sub-int/2addr p2, v0

    .line 23
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/input/internal/h7;->f(I)V

    .line 26
    invoke-direct {p0, p2}, Landroidx/compose/foundation/text/input/internal/h7;->e(I)V

    .line 29
    return-void

    .line 30
    :cond_1
    sub-int v0, p1, v0

    .line 32
    invoke-direct {p0, v0}, Landroidx/compose/foundation/text/input/internal/h7;->r(I)V

    .line 35
    sub-int/2addr p2, p1

    .line 36
    invoke-direct {p0, p2}, Landroidx/compose/foundation/text/input/internal/h7;->e(I)V

    .line 39
    return-void
.end method

.method private final h(I)V
    .locals 11

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/h7;->a:Landroidx/compose/foundation/text/input/internal/w3;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/w3;->H()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/h7;->m()I

    .line 13
    move-result v0

    .line 14
    if-lt v0, p1, :cond_1

    .line 16
    :goto_0
    return-void

    .line 17
    :cond_1
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/h7;->m()I

    .line 20
    move-result v0

    .line 21
    sub-int/2addr v0, p1

    .line 22
    add-int/lit16 v0, v0, 0x3e8

    .line 24
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/h7;->a:Landroidx/compose/foundation/text/input/internal/w3;

    .line 26
    iget v1, p0, Landroidx/compose/foundation/text/input/internal/h7;->b:I

    .line 28
    invoke-static {p1}, Landroidx/compose/foundation/text/input/internal/w3;->d(Landroidx/compose/foundation/text/input/internal/w3;)Landroidx/collection/y1;

    .line 31
    move-result-object v2

    .line 32
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/internal/w3;->C()I

    .line 35
    move-result v3

    .line 36
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/internal/w3;->F()I

    .line 39
    move-result v4

    .line 40
    const/4 v5, 0x0

    .line 41
    if-ne v3, v4, :cond_2

    .line 43
    goto/16 :goto_6

    .line 45
    :cond_2
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/internal/w3;->C()I

    .line 48
    move-result v3

    .line 49
    invoke-virtual {p1, v3}, Landroidx/compose/foundation/text/input/internal/w3;->y(I)I

    .line 52
    move-result v3

    .line 53
    if-lt v3, v1, :cond_13

    .line 55
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/internal/w3;->C()I

    .line 58
    move-result v3

    .line 59
    invoke-virtual {p1, v3}, Landroidx/compose/foundation/text/input/internal/w3;->z(I)I

    .line 62
    move-result v3

    .line 63
    const v4, 0x7fffffff

    .line 66
    if-le v3, v4, :cond_3

    .line 68
    goto/16 :goto_6

    .line 70
    :cond_3
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/internal/w3;->C()I

    .line 73
    move-result v3

    .line 74
    :goto_1
    move v6, v5

    .line 75
    :goto_2
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/internal/w3;->F()I

    .line 78
    move-result v7

    .line 79
    if-ne v3, v7, :cond_4

    .line 81
    goto/16 :goto_6

    .line 83
    :cond_4
    const/4 v7, 0x1

    .line 84
    if-eqz v6, :cond_10

    .line 86
    const/4 v8, 0x2

    .line 87
    if-eq v6, v7, :cond_8

    .line 89
    if-eq v6, v8, :cond_5

    .line 91
    goto :goto_2

    .line 92
    :cond_5
    invoke-virtual {p1, v3}, Landroidx/compose/foundation/text/input/internal/w3;->A(I)I

    .line 95
    move-result v9

    .line 96
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/internal/w3;->F()I

    .line 99
    move-result v10

    .line 100
    if-ne v9, v10, :cond_6

    .line 102
    goto :goto_3

    .line 103
    :cond_6
    invoke-virtual {p1, v3}, Landroidx/compose/foundation/text/input/internal/w3;->A(I)I

    .line 106
    move-result v6

    .line 107
    invoke-virtual {p1, v6}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 110
    move-result v6

    .line 111
    if-ne v3, v6, :cond_7

    .line 113
    move v6, v7

    .line 114
    goto :goto_3

    .line 115
    :cond_7
    move v6, v8

    .line 116
    :goto_3
    invoke-virtual {p1, v3}, Landroidx/compose/foundation/text/input/internal/w3;->A(I)I

    .line 119
    move-result v3

    .line 120
    goto :goto_2

    .line 121
    :cond_8
    invoke-virtual {p1, v3}, Landroidx/compose/foundation/text/input/internal/w3;->D(I)I

    .line 124
    move-result v6

    .line 125
    iget v7, p0, Landroidx/compose/foundation/text/input/internal/h7;->b:I

    .line 127
    if-lt v6, v7, :cond_9

    .line 129
    add-int/2addr v6, v0

    .line 130
    :cond_9
    invoke-virtual {p1, v3, v6}, Landroidx/compose/foundation/text/input/internal/w3;->c0(II)V

    .line 133
    invoke-virtual {p1, v3}, Landroidx/compose/foundation/text/input/internal/w3;->v(I)I

    .line 136
    move-result v6

    .line 137
    iget v7, p0, Landroidx/compose/foundation/text/input/internal/h7;->b:I

    .line 139
    if-lt v6, v7, :cond_a

    .line 141
    add-int/2addr v6, v0

    .line 142
    :cond_a
    invoke-virtual {p1, v3, v6}, Landroidx/compose/foundation/text/input/internal/w3;->V(II)V

    .line 145
    invoke-virtual {p1, v3}, Landroidx/compose/foundation/text/input/internal/w3;->z(I)I

    .line 148
    move-result v6

    .line 149
    iget v7, p0, Landroidx/compose/foundation/text/input/internal/h7;->b:I

    .line 151
    if-lt v6, v7, :cond_b

    .line 153
    add-int/2addr v6, v0

    .line 154
    :cond_b
    invoke-virtual {p1, v3, v6}, Landroidx/compose/foundation/text/input/internal/w3;->Y(II)V

    .line 157
    invoke-virtual {p1, v3}, Landroidx/compose/foundation/text/input/internal/w3;->y(I)I

    .line 160
    move-result v6

    .line 161
    iget v7, p0, Landroidx/compose/foundation/text/input/internal/h7;->b:I

    .line 163
    if-lt v6, v7, :cond_c

    .line 165
    add-int/2addr v6, v0

    .line 166
    :cond_c
    invoke-virtual {p1, v3, v6}, Landroidx/compose/foundation/text/input/internal/w3;->X(II)V

    .line 169
    invoke-virtual {p1, v3}, Landroidx/compose/foundation/text/input/internal/w3;->v(I)I

    .line 172
    move-result v6

    .line 173
    invoke-virtual {p1, v3}, Landroidx/compose/foundation/text/input/internal/w3;->D(I)I

    .line 176
    move-result v7

    .line 177
    if-gt v6, v7, :cond_d

    .line 179
    invoke-virtual {v2, v3}, Landroidx/collection/y1;->b0(I)Z

    .line 182
    :cond_d
    invoke-virtual {p1, v3}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 185
    move-result v6

    .line 186
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/internal/w3;->F()I

    .line 189
    move-result v7

    .line 190
    if-ne v6, v7, :cond_e

    .line 192
    goto :goto_4

    .line 193
    :cond_e
    invoke-virtual {p1, v3}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 196
    move-result v6

    .line 197
    invoke-virtual {p1, v6}, Landroidx/compose/foundation/text/input/internal/w3;->y(I)I

    .line 200
    move-result v6

    .line 201
    if-lt v6, v1, :cond_f

    .line 203
    invoke-virtual {p1, v3}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 206
    move-result v6

    .line 207
    invoke-virtual {p1, v6}, Landroidx/compose/foundation/text/input/internal/w3;->z(I)I

    .line 210
    move-result v6

    .line 211
    if-gt v6, v4, :cond_f

    .line 213
    invoke-virtual {p1, v3}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 216
    move-result v3

    .line 217
    goto/16 :goto_1

    .line 219
    :cond_f
    :goto_4
    move v6, v8

    .line 220
    goto/16 :goto_2

    .line 222
    :cond_10
    invoke-virtual {p1, v3}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 225
    move-result v6

    .line 226
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/internal/w3;->F()I

    .line 229
    move-result v8

    .line 230
    if-ne v6, v8, :cond_11

    .line 232
    goto :goto_5

    .line 233
    :cond_11
    invoke-virtual {p1, v3}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 236
    move-result v6

    .line 237
    invoke-virtual {p1, v6}, Landroidx/compose/foundation/text/input/internal/w3;->y(I)I

    .line 240
    move-result v6

    .line 241
    if-lt v6, v1, :cond_12

    .line 243
    invoke-virtual {p1, v3}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 246
    move-result v3

    .line 247
    goto/16 :goto_1

    .line 249
    :cond_12
    :goto_5
    move v6, v7

    .line 250
    goto/16 :goto_2

    .line 252
    :cond_13
    :goto_6
    iget-object v1, v2, Landroidx/collection/m0;->a:[I

    .line 254
    iget v3, v2, Landroidx/collection/m0;->b:I

    .line 256
    move v4, v5

    .line 257
    :goto_7
    if-ge v4, v3, :cond_14

    .line 259
    aget v6, v1, v4

    .line 261
    invoke-static {p1, v6, v5}, Landroidx/compose/foundation/text/input/internal/w3;->e(Landroidx/compose/foundation/text/input/internal/w3;IZ)V

    .line 264
    add-int/lit8 v4, v4, 0x1

    .line 266
    goto :goto_7

    .line 267
    :cond_14
    iput v5, v2, Landroidx/collection/m0;->b:I

    .line 269
    invoke-static {p1}, Landroidx/compose/foundation/text/input/internal/w3;->c(Landroidx/compose/foundation/text/input/internal/w3;)V

    .line 272
    iget p1, p0, Landroidx/compose/foundation/text/input/internal/h7;->c:I

    .line 274
    add-int/2addr p1, v0

    .line 275
    iput p1, p0, Landroidx/compose/foundation/text/input/internal/h7;->c:I

    .line 277
    return-void
.end method

.method private final i(I)I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/text/input/internal/h7;->b:I

    .line 3
    if-ge p1, v0, :cond_0

    .line 5
    return p1

    .line 6
    :cond_0
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/h7;->m()I

    .line 9
    move-result v0

    .line 10
    sub-int/2addr p1, v0

    .line 11
    return p1
.end method

.method private static final k(Ljava/util/List;Landroidx/compose/foundation/text/input/internal/h7;Ljava/lang/Object;II)Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/text/f$e;

    .line 3
    invoke-direct {p1, p3}, Landroidx/compose/foundation/text/input/internal/h7;->i(I)I

    .line 6
    move-result p3

    .line 7
    invoke-direct {p1, p4}, Landroidx/compose/foundation/text/input/internal/h7;->i(I)I

    .line 10
    move-result p1

    .line 11
    invoke-direct {v0, p2, p3, p1}, Landroidx/compose/ui/text/f$e;-><init>(Ljava/lang/Object;II)V

    .line 14
    invoke-interface {p0, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 17
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 19
    return-object p0
.end method

.method private final m()I
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/text/input/internal/h7;->c:I

    .line 3
    iget v1, p0, Landroidx/compose/foundation/text/input/internal/h7;->b:I

    .line 5
    sub-int/2addr v0, v1

    .line 6
    return v0
.end method

.method private static final p(Ljava/util/List;Landroidx/compose/foundation/text/input/internal/h7;Ljava/lang/Object;II)Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/text/f$e;

    .line 3
    invoke-direct {p1, p3}, Landroidx/compose/foundation/text/input/internal/h7;->i(I)I

    .line 6
    move-result p3

    .line 7
    invoke-direct {p1, p4}, Landroidx/compose/foundation/text/input/internal/h7;->i(I)I

    .line 10
    move-result p1

    .line 11
    invoke-direct {v0, p2, p3, p1}, Landroidx/compose/ui/text/f$e;-><init>(Ljava/lang/Object;II)V

    .line 14
    invoke-interface {p0, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 17
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 19
    return-object p0
.end method

.method private final q(I)V
    .locals 11

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    return-void

    .line 4
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/h7;->a:Landroidx/compose/foundation/text/input/internal/w3;

    .line 6
    iget v1, p0, Landroidx/compose/foundation/text/input/internal/h7;->b:I

    .line 8
    sub-int v2, v1, p1

    .line 10
    invoke-static {v0}, Landroidx/compose/foundation/text/input/internal/w3;->d(Landroidx/compose/foundation/text/input/internal/w3;)Landroidx/collection/y1;

    .line 13
    move-result-object v3

    .line 14
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/w3;->C()I

    .line 17
    move-result v4

    .line 18
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/w3;->F()I

    .line 21
    move-result v5

    .line 22
    const/4 v6, 0x0

    .line 23
    if-ne v4, v5, :cond_1

    .line 25
    goto/16 :goto_5

    .line 27
    :cond_1
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/w3;->C()I

    .line 30
    move-result v4

    .line 31
    invoke-virtual {v0, v4}, Landroidx/compose/foundation/text/input/internal/w3;->y(I)I

    .line 34
    move-result v4

    .line 35
    if-lt v4, v2, :cond_12

    .line 37
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/w3;->C()I

    .line 40
    move-result v4

    .line 41
    invoke-virtual {v0, v4}, Landroidx/compose/foundation/text/input/internal/w3;->z(I)I

    .line 44
    move-result v4

    .line 45
    if-le v4, v1, :cond_2

    .line 47
    goto/16 :goto_5

    .line 49
    :cond_2
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/w3;->C()I

    .line 52
    move-result v4

    .line 53
    :goto_0
    move v5, v6

    .line 54
    :goto_1
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/w3;->F()I

    .line 57
    move-result v7

    .line 58
    if-ne v4, v7, :cond_3

    .line 60
    goto/16 :goto_5

    .line 62
    :cond_3
    const/4 v7, 0x1

    .line 63
    if-eqz v5, :cond_f

    .line 65
    const/4 v8, 0x2

    .line 66
    if-eq v5, v7, :cond_7

    .line 68
    if-eq v5, v8, :cond_4

    .line 70
    goto :goto_1

    .line 71
    :cond_4
    invoke-virtual {v0, v4}, Landroidx/compose/foundation/text/input/internal/w3;->A(I)I

    .line 74
    move-result v9

    .line 75
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/w3;->F()I

    .line 78
    move-result v10

    .line 79
    if-ne v9, v10, :cond_5

    .line 81
    goto :goto_2

    .line 82
    :cond_5
    invoke-virtual {v0, v4}, Landroidx/compose/foundation/text/input/internal/w3;->A(I)I

    .line 85
    move-result v5

    .line 86
    invoke-virtual {v0, v5}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 89
    move-result v5

    .line 90
    if-ne v4, v5, :cond_6

    .line 92
    move v5, v7

    .line 93
    goto :goto_2

    .line 94
    :cond_6
    move v5, v8

    .line 95
    :goto_2
    invoke-virtual {v0, v4}, Landroidx/compose/foundation/text/input/internal/w3;->A(I)I

    .line 98
    move-result v4

    .line 99
    goto :goto_1

    .line 100
    :cond_7
    invoke-virtual {v0, v4}, Landroidx/compose/foundation/text/input/internal/w3;->D(I)I

    .line 103
    move-result v5

    .line 104
    iget v7, p0, Landroidx/compose/foundation/text/input/internal/h7;->b:I

    .line 106
    sub-int v9, v7, p1

    .line 108
    if-ge v5, v7, :cond_8

    .line 110
    if-gt v9, v5, :cond_8

    .line 112
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/h7;->m()I

    .line 115
    move-result v7

    .line 116
    add-int/2addr v5, v7

    .line 117
    :cond_8
    invoke-virtual {v0, v4, v5}, Landroidx/compose/foundation/text/input/internal/w3;->c0(II)V

    .line 120
    invoke-virtual {v0, v4}, Landroidx/compose/foundation/text/input/internal/w3;->v(I)I

    .line 123
    move-result v5

    .line 124
    iget v7, p0, Landroidx/compose/foundation/text/input/internal/h7;->b:I

    .line 126
    sub-int v9, v7, p1

    .line 128
    if-ge v5, v7, :cond_9

    .line 130
    if-gt v9, v5, :cond_9

    .line 132
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/h7;->m()I

    .line 135
    move-result v7

    .line 136
    add-int/2addr v5, v7

    .line 137
    :cond_9
    invoke-virtual {v0, v4, v5}, Landroidx/compose/foundation/text/input/internal/w3;->V(II)V

    .line 140
    invoke-virtual {v0, v4}, Landroidx/compose/foundation/text/input/internal/w3;->z(I)I

    .line 143
    move-result v5

    .line 144
    iget v7, p0, Landroidx/compose/foundation/text/input/internal/h7;->b:I

    .line 146
    sub-int v9, v7, p1

    .line 148
    if-ge v5, v7, :cond_a

    .line 150
    if-gt v9, v5, :cond_a

    .line 152
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/h7;->m()I

    .line 155
    move-result v7

    .line 156
    add-int/2addr v5, v7

    .line 157
    :cond_a
    invoke-virtual {v0, v4, v5}, Landroidx/compose/foundation/text/input/internal/w3;->Y(II)V

    .line 160
    invoke-virtual {v0, v4}, Landroidx/compose/foundation/text/input/internal/w3;->y(I)I

    .line 163
    move-result v5

    .line 164
    iget v7, p0, Landroidx/compose/foundation/text/input/internal/h7;->b:I

    .line 166
    sub-int v9, v7, p1

    .line 168
    if-ge v5, v7, :cond_b

    .line 170
    if-gt v9, v5, :cond_b

    .line 172
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/h7;->m()I

    .line 175
    move-result v7

    .line 176
    add-int/2addr v5, v7

    .line 177
    :cond_b
    invoke-virtual {v0, v4, v5}, Landroidx/compose/foundation/text/input/internal/w3;->X(II)V

    .line 180
    invoke-virtual {v0, v4}, Landroidx/compose/foundation/text/input/internal/w3;->v(I)I

    .line 183
    move-result v5

    .line 184
    invoke-virtual {v0, v4}, Landroidx/compose/foundation/text/input/internal/w3;->D(I)I

    .line 187
    move-result v7

    .line 188
    if-gt v5, v7, :cond_c

    .line 190
    invoke-virtual {v3, v4}, Landroidx/collection/y1;->b0(I)Z

    .line 193
    :cond_c
    invoke-virtual {v0, v4}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 196
    move-result v5

    .line 197
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/w3;->F()I

    .line 200
    move-result v7

    .line 201
    if-ne v5, v7, :cond_d

    .line 203
    goto :goto_3

    .line 204
    :cond_d
    invoke-virtual {v0, v4}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 207
    move-result v5

    .line 208
    invoke-virtual {v0, v5}, Landroidx/compose/foundation/text/input/internal/w3;->y(I)I

    .line 211
    move-result v5

    .line 212
    if-lt v5, v2, :cond_e

    .line 214
    invoke-virtual {v0, v4}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 217
    move-result v5

    .line 218
    invoke-virtual {v0, v5}, Landroidx/compose/foundation/text/input/internal/w3;->z(I)I

    .line 221
    move-result v5

    .line 222
    if-gt v5, v1, :cond_e

    .line 224
    invoke-virtual {v0, v4}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 227
    move-result v4

    .line 228
    goto/16 :goto_0

    .line 230
    :cond_e
    :goto_3
    move v5, v8

    .line 231
    goto/16 :goto_1

    .line 233
    :cond_f
    invoke-virtual {v0, v4}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 236
    move-result v5

    .line 237
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/w3;->F()I

    .line 240
    move-result v8

    .line 241
    if-ne v5, v8, :cond_10

    .line 243
    goto :goto_4

    .line 244
    :cond_10
    invoke-virtual {v0, v4}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 247
    move-result v5

    .line 248
    invoke-virtual {v0, v5}, Landroidx/compose/foundation/text/input/internal/w3;->y(I)I

    .line 251
    move-result v5

    .line 252
    if-lt v5, v2, :cond_11

    .line 254
    invoke-virtual {v0, v4}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 257
    move-result v4

    .line 258
    goto/16 :goto_0

    .line 260
    :cond_11
    :goto_4
    move v5, v7

    .line 261
    goto/16 :goto_1

    .line 263
    :cond_12
    :goto_5
    iget-object v1, v3, Landroidx/collection/m0;->a:[I

    .line 265
    iget v2, v3, Landroidx/collection/m0;->b:I

    .line 267
    move v4, v6

    .line 268
    :goto_6
    if-ge v4, v2, :cond_13

    .line 270
    aget v5, v1, v4

    .line 272
    invoke-static {v0, v5, v6}, Landroidx/compose/foundation/text/input/internal/w3;->e(Landroidx/compose/foundation/text/input/internal/w3;IZ)V

    .line 275
    add-int/lit8 v4, v4, 0x1

    .line 277
    goto :goto_6

    .line 278
    :cond_13
    iput v6, v3, Landroidx/collection/m0;->b:I

    .line 280
    invoke-static {v0}, Landroidx/compose/foundation/text/input/internal/w3;->c(Landroidx/compose/foundation/text/input/internal/w3;)V

    .line 283
    iget v0, p0, Landroidx/compose/foundation/text/input/internal/h7;->b:I

    .line 285
    sub-int/2addr v0, p1

    .line 286
    iput v0, p0, Landroidx/compose/foundation/text/input/internal/h7;->b:I

    .line 288
    iget v0, p0, Landroidx/compose/foundation/text/input/internal/h7;->c:I

    .line 290
    sub-int/2addr v0, p1

    .line 291
    iput v0, p0, Landroidx/compose/foundation/text/input/internal/h7;->c:I

    .line 293
    return-void
.end method

.method private final r(I)V
    .locals 11

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    return-void

    .line 4
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/h7;->a:Landroidx/compose/foundation/text/input/internal/w3;

    .line 6
    iget v1, p0, Landroidx/compose/foundation/text/input/internal/h7;->c:I

    .line 8
    add-int v2, v1, p1

    .line 10
    invoke-static {v0}, Landroidx/compose/foundation/text/input/internal/w3;->d(Landroidx/compose/foundation/text/input/internal/w3;)Landroidx/collection/y1;

    .line 13
    move-result-object v3

    .line 14
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/w3;->C()I

    .line 17
    move-result v4

    .line 18
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/w3;->F()I

    .line 21
    move-result v5

    .line 22
    const/4 v6, 0x0

    .line 23
    if-ne v4, v5, :cond_1

    .line 25
    goto/16 :goto_5

    .line 27
    :cond_1
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/w3;->C()I

    .line 30
    move-result v4

    .line 31
    invoke-virtual {v0, v4}, Landroidx/compose/foundation/text/input/internal/w3;->y(I)I

    .line 34
    move-result v4

    .line 35
    if-lt v4, v1, :cond_12

    .line 37
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/w3;->C()I

    .line 40
    move-result v4

    .line 41
    invoke-virtual {v0, v4}, Landroidx/compose/foundation/text/input/internal/w3;->z(I)I

    .line 44
    move-result v4

    .line 45
    if-le v4, v2, :cond_2

    .line 47
    goto/16 :goto_5

    .line 49
    :cond_2
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/w3;->C()I

    .line 52
    move-result v4

    .line 53
    :goto_0
    move v5, v6

    .line 54
    :goto_1
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/w3;->F()I

    .line 57
    move-result v7

    .line 58
    if-ne v4, v7, :cond_3

    .line 60
    goto/16 :goto_5

    .line 62
    :cond_3
    const/4 v7, 0x1

    .line 63
    if-eqz v5, :cond_f

    .line 65
    const/4 v8, 0x2

    .line 66
    if-eq v5, v7, :cond_7

    .line 68
    if-eq v5, v8, :cond_4

    .line 70
    goto :goto_1

    .line 71
    :cond_4
    invoke-virtual {v0, v4}, Landroidx/compose/foundation/text/input/internal/w3;->A(I)I

    .line 74
    move-result v9

    .line 75
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/w3;->F()I

    .line 78
    move-result v10

    .line 79
    if-ne v9, v10, :cond_5

    .line 81
    goto :goto_2

    .line 82
    :cond_5
    invoke-virtual {v0, v4}, Landroidx/compose/foundation/text/input/internal/w3;->A(I)I

    .line 85
    move-result v5

    .line 86
    invoke-virtual {v0, v5}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 89
    move-result v5

    .line 90
    if-ne v4, v5, :cond_6

    .line 92
    move v5, v7

    .line 93
    goto :goto_2

    .line 94
    :cond_6
    move v5, v8

    .line 95
    :goto_2
    invoke-virtual {v0, v4}, Landroidx/compose/foundation/text/input/internal/w3;->A(I)I

    .line 98
    move-result v4

    .line 99
    goto :goto_1

    .line 100
    :cond_7
    invoke-virtual {v0, v4}, Landroidx/compose/foundation/text/input/internal/w3;->D(I)I

    .line 103
    move-result v5

    .line 104
    iget v7, p0, Landroidx/compose/foundation/text/input/internal/h7;->c:I

    .line 106
    add-int v9, v7, p1

    .line 108
    if-ge v5, v9, :cond_8

    .line 110
    if-gt v7, v5, :cond_8

    .line 112
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/h7;->m()I

    .line 115
    move-result v7

    .line 116
    sub-int/2addr v5, v7

    .line 117
    :cond_8
    invoke-virtual {v0, v4, v5}, Landroidx/compose/foundation/text/input/internal/w3;->c0(II)V

    .line 120
    invoke-virtual {v0, v4}, Landroidx/compose/foundation/text/input/internal/w3;->v(I)I

    .line 123
    move-result v5

    .line 124
    iget v7, p0, Landroidx/compose/foundation/text/input/internal/h7;->c:I

    .line 126
    add-int v9, v7, p1

    .line 128
    if-ge v5, v9, :cond_9

    .line 130
    if-gt v7, v5, :cond_9

    .line 132
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/h7;->m()I

    .line 135
    move-result v7

    .line 136
    sub-int/2addr v5, v7

    .line 137
    :cond_9
    invoke-virtual {v0, v4, v5}, Landroidx/compose/foundation/text/input/internal/w3;->V(II)V

    .line 140
    invoke-virtual {v0, v4}, Landroidx/compose/foundation/text/input/internal/w3;->z(I)I

    .line 143
    move-result v5

    .line 144
    iget v7, p0, Landroidx/compose/foundation/text/input/internal/h7;->c:I

    .line 146
    add-int v9, v7, p1

    .line 148
    if-ge v5, v9, :cond_a

    .line 150
    if-gt v7, v5, :cond_a

    .line 152
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/h7;->m()I

    .line 155
    move-result v7

    .line 156
    sub-int/2addr v5, v7

    .line 157
    :cond_a
    invoke-virtual {v0, v4, v5}, Landroidx/compose/foundation/text/input/internal/w3;->Y(II)V

    .line 160
    invoke-virtual {v0, v4}, Landroidx/compose/foundation/text/input/internal/w3;->y(I)I

    .line 163
    move-result v5

    .line 164
    iget v7, p0, Landroidx/compose/foundation/text/input/internal/h7;->c:I

    .line 166
    add-int v9, v7, p1

    .line 168
    if-ge v5, v9, :cond_b

    .line 170
    if-gt v7, v5, :cond_b

    .line 172
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/h7;->m()I

    .line 175
    move-result v7

    .line 176
    sub-int/2addr v5, v7

    .line 177
    :cond_b
    invoke-virtual {v0, v4, v5}, Landroidx/compose/foundation/text/input/internal/w3;->X(II)V

    .line 180
    invoke-virtual {v0, v4}, Landroidx/compose/foundation/text/input/internal/w3;->v(I)I

    .line 183
    move-result v5

    .line 184
    invoke-virtual {v0, v4}, Landroidx/compose/foundation/text/input/internal/w3;->D(I)I

    .line 187
    move-result v7

    .line 188
    if-gt v5, v7, :cond_c

    .line 190
    invoke-virtual {v3, v4}, Landroidx/collection/y1;->b0(I)Z

    .line 193
    :cond_c
    invoke-virtual {v0, v4}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 196
    move-result v5

    .line 197
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/w3;->F()I

    .line 200
    move-result v7

    .line 201
    if-ne v5, v7, :cond_d

    .line 203
    goto :goto_3

    .line 204
    :cond_d
    invoke-virtual {v0, v4}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 207
    move-result v5

    .line 208
    invoke-virtual {v0, v5}, Landroidx/compose/foundation/text/input/internal/w3;->y(I)I

    .line 211
    move-result v5

    .line 212
    if-lt v5, v1, :cond_e

    .line 214
    invoke-virtual {v0, v4}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 217
    move-result v5

    .line 218
    invoke-virtual {v0, v5}, Landroidx/compose/foundation/text/input/internal/w3;->z(I)I

    .line 221
    move-result v5

    .line 222
    if-gt v5, v2, :cond_e

    .line 224
    invoke-virtual {v0, v4}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 227
    move-result v4

    .line 228
    goto/16 :goto_0

    .line 230
    :cond_e
    :goto_3
    move v5, v8

    .line 231
    goto/16 :goto_1

    .line 233
    :cond_f
    invoke-virtual {v0, v4}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 236
    move-result v5

    .line 237
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/w3;->F()I

    .line 240
    move-result v8

    .line 241
    if-ne v5, v8, :cond_10

    .line 243
    goto :goto_4

    .line 244
    :cond_10
    invoke-virtual {v0, v4}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 247
    move-result v5

    .line 248
    invoke-virtual {v0, v5}, Landroidx/compose/foundation/text/input/internal/w3;->y(I)I

    .line 251
    move-result v5

    .line 252
    if-lt v5, v1, :cond_11

    .line 254
    invoke-virtual {v0, v4}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 257
    move-result v4

    .line 258
    goto/16 :goto_0

    .line 260
    :cond_11
    :goto_4
    move v5, v7

    .line 261
    goto/16 :goto_1

    .line 263
    :cond_12
    :goto_5
    iget-object v1, v3, Landroidx/collection/m0;->a:[I

    .line 265
    iget v2, v3, Landroidx/collection/m0;->b:I

    .line 267
    move v4, v6

    .line 268
    :goto_6
    if-ge v4, v2, :cond_13

    .line 270
    aget v5, v1, v4

    .line 272
    invoke-static {v0, v5, v6}, Landroidx/compose/foundation/text/input/internal/w3;->e(Landroidx/compose/foundation/text/input/internal/w3;IZ)V

    .line 275
    add-int/lit8 v4, v4, 0x1

    .line 277
    goto :goto_6

    .line 278
    :cond_13
    iput v6, v3, Landroidx/collection/m0;->b:I

    .line 280
    invoke-static {v0}, Landroidx/compose/foundation/text/input/internal/w3;->c(Landroidx/compose/foundation/text/input/internal/w3;)V

    .line 283
    iget v0, p0, Landroidx/compose/foundation/text/input/internal/h7;->b:I

    .line 285
    add-int/2addr v0, p1

    .line 286
    iput v0, p0, Landroidx/compose/foundation/text/input/internal/h7;->b:I

    .line 288
    iget v0, p0, Landroidx/compose/foundation/text/input/internal/h7;->c:I

    .line 290
    add-int/2addr v0, p1

    .line 291
    iput v0, p0, Landroidx/compose/foundation/text/input/internal/h7;->c:I

    .line 293
    return-void
.end method

.method private final s(I)I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/text/input/internal/h7;->b:I

    .line 3
    if-ge p1, v0, :cond_0

    .line 5
    return p1

    .line 6
    :cond_0
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/h7;->m()I

    .line 9
    move-result v0

    .line 10
    add-int/2addr p1, v0

    .line 11
    return p1
.end method


# virtual methods
.method public final c(Ljava/lang/Object;II)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;II)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p2}, Landroidx/compose/foundation/text/input/internal/h7;->s(I)I

    .line 4
    move-result p2

    .line 5
    invoke-direct {p0, p3}, Landroidx/compose/foundation/text/input/internal/h7;->s(I)I

    .line 8
    move-result p3

    .line 9
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/h7;->a:Landroidx/compose/foundation/text/input/internal/w3;

    .line 11
    invoke-virtual {v0, p1, p2, p3}, Landroidx/compose/foundation/text/input/internal/w3;->g(Ljava/lang/Object;II)Z

    .line 14
    move-result p1

    .line 15
    return p1
.end method

.method public final d()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/h7;->a:Landroidx/compose/foundation/text/input/internal/w3;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/w3;->k()V

    .line 6
    return-void
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    if-ne p0, p1, :cond_0

    .line 3
    const/4 p1, 0x1

    .line 4
    return p1

    .line 5
    :cond_0
    instance-of v0, p1, Landroidx/compose/foundation/text/input/internal/h7;

    .line 7
    if-nez v0, :cond_1

    .line 9
    const/4 p1, 0x0

    .line 10
    return p1

    .line 11
    :cond_1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/h7;->a:Landroidx/compose/foundation/text/input/internal/w3;

    .line 13
    check-cast p1, Landroidx/compose/foundation/text/input/internal/h7;

    .line 15
    iget-object p1, p1, Landroidx/compose/foundation/text/input/internal/h7;->a:Landroidx/compose/foundation/text/input/internal/w3;

    .line 17
    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 20
    move-result p1

    .line 21
    return p1
.end method

.method public hashCode()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/h7;->a:Landroidx/compose/foundation/text/input/internal/w3;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/w3;->hashCode()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final j()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/compose/ui/text/f$e<",
            "TT;>;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/h7;->a:Landroidx/compose/foundation/text/input/internal/w3;

    .line 8
    new-instance v2, Landroidx/compose/foundation/text/input/internal/f7;

    .line 10
    invoke-direct {v2, v0, p0}, Landroidx/compose/foundation/text/input/internal/f7;-><init>(Ljava/util/List;Landroidx/compose/foundation/text/input/internal/h7;)V

    .line 13
    invoke-virtual {v1, v2}, Landroidx/compose/foundation/text/input/internal/w3;->o(Lkotlin/jvm/functions/Function3;)V

    .line 16
    return-object v0
.end method

.method public final l()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/text/input/internal/h7;->c:I

    .line 3
    return v0
.end method

.method public final n()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/text/input/internal/h7;->b:I

    .line 3
    return v0
.end method

.method public final o(II)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)",
            "Ljava/util/List<",
            "Landroidx/compose/ui/text/f$e<",
            "TT;>;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    if-le p1, p2, :cond_0

    .line 3
    sget-object p1, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 5
    return-object p1

    .line 6
    :cond_0
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/input/internal/h7;->s(I)I

    .line 9
    move-result p1

    .line 10
    invoke-direct {p0, p2}, Landroidx/compose/foundation/text/input/internal/h7;->s(I)I

    .line 13
    move-result p2

    .line 14
    new-instance v0, Ljava/util/ArrayList;

    .line 16
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 19
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/h7;->a:Landroidx/compose/foundation/text/input/internal/w3;

    .line 21
    new-instance v2, Landroidx/compose/foundation/text/input/internal/g7;

    .line 23
    invoke-direct {v2, v0, p0}, Landroidx/compose/foundation/text/input/internal/g7;-><init>(Ljava/util/List;Landroidx/compose/foundation/text/input/internal/h7;)V

    .line 26
    invoke-virtual {v1, p1, p2, v2}, Landroidx/compose/foundation/text/input/internal/w3;->p(IILkotlin/jvm/functions/Function3;)V

    .line 29
    return-object v0
.end method

.method public final t(Ljava/lang/Object;II)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;II)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p2}, Landroidx/compose/foundation/text/input/internal/h7;->s(I)I

    .line 4
    move-result p2

    .line 5
    invoke-direct {p0, p3}, Landroidx/compose/foundation/text/input/internal/h7;->s(I)I

    .line 8
    move-result p3

    .line 9
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/h7;->a:Landroidx/compose/foundation/text/input/internal/w3;

    .line 11
    invoke-virtual {v0, p1, p2, p3}, Landroidx/compose/foundation/text/input/internal/w3;->P(Ljava/lang/Object;II)Z

    .line 14
    move-result p1

    .line 15
    return p1
.end method

.method public final u(III)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/h7;->a:Landroidx/compose/foundation/text/input/internal/w3;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/w3;->H()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    const/4 p1, 0x0

    .line 10
    return p1

    .line 11
    :cond_0
    sub-int v0, p2, p1

    .line 13
    sub-int v0, p3, v0

    .line 15
    invoke-direct {p0, v0}, Landroidx/compose/foundation/text/input/internal/h7;->h(I)V

    .line 18
    invoke-direct {p0, p1, p2}, Landroidx/compose/foundation/text/input/internal/h7;->g(II)V

    .line 21
    iget p1, p0, Landroidx/compose/foundation/text/input/internal/h7;->b:I

    .line 23
    add-int/2addr p1, p3

    .line 24
    iput p1, p0, Landroidx/compose/foundation/text/input/internal/h7;->b:I

    .line 26
    const/4 p1, 0x1

    .line 27
    return p1
.end method

.method public final v(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/foundation/text/input/internal/h7;->c:I

    .line 3
    return-void
.end method

.method public final w(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/foundation/text/input/internal/h7;->b:I

    .line 3
    return-void
.end method
