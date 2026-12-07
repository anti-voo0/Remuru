.class public abstract Landroidx/compose/foundation/lazy/layout/i;
.super Ljava/lang/Object;
.source "CacheWindowLogic.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nCacheWindowLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CacheWindowLogic.kt\nandroidx/compose/foundation/lazy/layout/CacheWindowLogic\n+ 2 CacheWindowLogic.kt\nandroidx/compose/foundation/lazy/layout/CacheWindowLogicKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 IntObjectMap.kt\nandroidx/collection/MutableIntObjectMap\n+ 5 IntObjectMap.kt\nandroidx/collection/IntObjectMap\n+ 6 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 7 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 8 IntIntMap.kt\nandroidx/collection/IntIntMap\n+ 9 IntSet.kt\nandroidx/collection/IntSet\n*L\n1#1,667:1\n654#2,4:668\n654#2,4:672\n654#2,4:676\n642#2,4:681\n654#2,4:685\n654#2,4:689\n654#2,4:693\n654#2,4:697\n654#2,4:701\n654#2,4:735\n654#2,4:739\n654#2,4:743\n654#2,4:747\n654#2,4:756\n654#2,4:765\n654#2,4:769\n654#2,4:778\n654#2,4:787\n654#2,4:796\n654#2,4:877\n654#2,4:911\n654#2,4:915\n1#3:680\n747#4:705\n749#4:719\n750#4,3:725\n753#4:734\n354#5,6:706\n364#5,3:713\n367#5,2:717\n370#5,6:728\n390#5,3:805\n354#5,6:808\n364#5,3:815\n367#5,9:819\n393#5:828\n390#5,3:853\n354#5,6:856\n364#5,3:863\n367#5,9:867\n393#5:876\n1399#6:712\n1270#6:716\n1399#6:814\n1270#6:818\n1399#6:838\n1270#6:842\n1399#6:862\n1270#6:866\n1399#6:892\n1270#6:896\n35#7,5:720\n35#7,5:751\n35#7,5:760\n35#7,5:773\n35#7,5:782\n35#7,5:791\n35#7,5:800\n35#7,5:899\n395#8,3:829\n359#8,6:832\n369#8,3:839\n372#8,9:843\n398#8:852\n255#9,4:881\n225#9,7:885\n236#9,3:893\n239#9,2:897\n242#9,6:904\n259#9:910\n*S KotlinDebug\n*F\n+ 1 CacheWindowLogic.kt\nandroidx/compose/foundation/lazy/layout/CacheWindowLogic\n*L\n91#1:668,4\n97#1:672,4\n113#1:676,4\n140#1:681,4\n149#1:685,4\n163#1:689,4\n185#1:693,4\n209#1:697,4\n236#1:701,4\n337#1:735,4\n375#1:739,4\n457#1:743,4\n461#1:747,4\n466#1:756,4\n476#1:765,4\n480#1:769,4\n485#1:778,4\n530#1:787,4\n547#1:796,4\n567#1:877,4\n581#1:911,4\n598#1:915,4\n284#1:705\n284#1:719\n284#1:725,3\n284#1:734\n284#1:706,6\n284#1:713,3\n284#1:717,2\n284#1:728,6\n562#1:805,3\n562#1:808,6\n562#1:815,3\n562#1:819,9\n562#1:828\n565#1:853,3\n565#1:856,6\n565#1:863,3\n565#1:867,9\n565#1:876\n284#1:712\n284#1:716\n562#1:814\n562#1:818\n564#1:838\n564#1:842\n565#1:862\n565#1:866\n569#1:892\n569#1:896\n285#1:720,5\n462#1:751,5\n471#1:760,5\n481#1:773,5\n490#1:782,5\n543#1:791,5\n556#1:800,5\n570#1:899,5\n564#1:829,3\n564#1:832,6\n564#1:839,3\n564#1:843,9\n564#1:852\n569#1:881,4\n569#1:885,7\n569#1:893,3\n569#1:897,2\n569#1:904,6\n569#1:910\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0007\n\u0002\u0008\u0007\n\u0002\u0010\u0008\n\u0002\u0008\u0015\n\u0002\u0018\u0002\n\u0002\u0008\u0015\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0016\u0008!\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0013\u0010\u000c\u001a\u00020\u0008*\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0013\u0010\u000e\u001a\u00020\u0008*\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\rJ\u001b\u0010\u0011\u001a\u00020\u0008*\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u001b\u0010\u0013\u001a\u00020\u0008*\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0012J\u001b\u0010\u0015\u001a\u00020\u0008*\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0016JK\u0010\u001f\u001a\u00020\u0008*\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u001f\u0010 JG\u0010#\u001a\u00020\u00082\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u00172\u0006\u0010!\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020\u0017H\u0002\u00a2\u0006\u0004\u0008#\u0010$J#\u0010\'\u001a\u00020\u0017*\u00020\u000b2\u0006\u0010%\u001a\u00020\u00172\u0006\u0010&\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\'\u0010(J\u001f\u0010*\u001a\u00020\u00082\u0006\u0010%\u001a\u00020\u00172\u0006\u0010)\u001a\u00020\u0017H\u0002\u00a2\u0006\u0004\u0008*\u0010+J\'\u0010.\u001a\u00020-2\u0006\u0010%\u001a\u00020\u00172\u0006\u0010)\u001a\u00020\u00172\u0006\u0010,\u001a\u00020\u0001H\u0002\u00a2\u0006\u0004\u0008.\u0010/J\'\u00100\u001a\u00020\u00082\u0006\u0010%\u001a\u00020\u00172\u0006\u0010,\u001a\u00020\u00012\u0006\u0010)\u001a\u00020\u0017H\u0002\u00a2\u0006\u0004\u00080\u00101J\u001f\u00102\u001a\u00020\u00082\u0006\u0010%\u001a\u00020\u00172\u0006\u0010)\u001a\u00020\u0017H\u0002\u00a2\u0006\u0004\u00082\u0010+J\u001f\u00105\u001a\u00020\u00082\u0006\u00103\u001a\u00020\u00172\u0006\u00104\u001a\u00020\u0017H\u0002\u00a2\u0006\u0004\u00085\u0010+J#\u00107\u001a\u00020\u0008*\u00020\u000b2\u0006\u0010%\u001a\u00020\u00172\u0006\u00106\u001a\u00020\u0017H\u0002\u00a2\u0006\u0004\u00087\u00108J\u0013\u00109\u001a\u00020\u0008*\u00020\u000bH\u0002\u00a2\u0006\u0004\u00089\u0010\rJ\u0019\u0010:\u001a\u00020\u0008*\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000f\u00a2\u0006\u0004\u0008:\u0010\u0012J\u0011\u0010;\u001a\u00020\u0008*\u00020\u000b\u00a2\u0006\u0004\u0008;\u0010\rJ\r\u0010<\u001a\u00020\u0004\u00a2\u0006\u0004\u0008<\u0010=J\r\u0010>\u001a\u00020\u0008\u00a2\u0006\u0004\u0008>\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008?\u0010@R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008A\u0010BR \u0010H\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020E0D0C8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008F\u0010GR\u0014\u0010L\u001a\u00020I8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008J\u0010KR\u0014\u0010P\u001a\u00020M8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008N\u0010OR\u001a\u0010R\u001a\u0008\u0012\u0004\u0012\u00020-0C8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008Q\u0010GR\u0016\u0010T\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008S\u00109R\u0016\u0010V\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008U\u0010.R\u0016\u0010X\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008W\u0010BR$\u0010]\u001a\u00020\u00172\u0006\u0010Y\u001a\u00020\u00178\u0000@BX\u0080\u000e\u00a2\u0006\u000c\n\u0004\u0008Z\u0010.\u001a\u0004\u0008[\u0010\\R$\u0010_\u001a\u00020\u00172\u0006\u0010Y\u001a\u00020\u00178\u0000@BX\u0080\u000e\u00a2\u0006\u000c\n\u0004\u0008*\u0010.\u001a\u0004\u0008^\u0010\\R\u0016\u0010`\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00080\u0010.R\u0016\u0010a\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00082\u0010.R\u0016\u0010b\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010BR\u0016\u0010\"\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010.\u00a8\u0006c"
    }
    d2 = {
        "Landroidx/compose/foundation/lazy/layout/i;",
        "",
        "Landroidx/compose/foundation/lazy/layout/b0;",
        "cacheWindow",
        "",
        "enableInitialPrefetch",
        "<init>",
        "(Landroidx/compose/foundation/lazy/layout/b0;Z)V",
        "",
        "H",
        "()V",
        "Landroidx/compose/foundation/lazy/layout/k;",
        "v",
        "(Landroidx/compose/foundation/lazy/layout/k;)V",
        "w",
        "",
        "delta",
        "n",
        "(Landroidx/compose/foundation/lazy/layout/k;F)V",
        "o",
        "refillForward",
        "C",
        "(Landroidx/compose/foundation/lazy/layout/k;Z)V",
        "",
        "visibleWindowStart",
        "visibleWindowEnd",
        "prefetchForwardWindow",
        "mainAxisExtraSpaceEnd",
        "mainAxisExtraSpaceStart",
        "scrollDelta",
        "applyForwardPrefetch",
        "z",
        "(Landroidx/compose/foundation/lazy/layout/k;IIIIIFZ)V",
        "keepAroundWindow",
        "itemsCount",
        "y",
        "(IIIIIFI)V",
        "index",
        "isUrgent",
        "p",
        "(Landroidx/compose/foundation/lazy/layout/k;IZ)I",
        "size",
        "k",
        "(II)V",
        "key",
        "Landroidx/compose/foundation/lazy/layout/l;",
        "I",
        "(IILjava/lang/Object;)Landroidx/compose/foundation/lazy/layout/l;",
        "l",
        "(ILjava/lang/Object;I)V",
        "m",
        "startLine",
        "endLine",
        "D",
        "itemSize",
        "x",
        "(Landroidx/compose/foundation/lazy/layout/k;II)V",
        "F",
        "A",
        "B",
        "u",
        "()Z",
        "E",
        "a",
        "Landroidx/compose/foundation/lazy/layout/b0;",
        "b",
        "Z",
        "Landroidx/collection/a2;",
        "",
        "Landroidx/compose/foundation/lazy/layout/t1$b;",
        "c",
        "Landroidx/collection/a2;",
        "prefetchWindowHandles",
        "Landroidx/collection/b2;",
        "d",
        "Landroidx/collection/b2;",
        "indicesToRemove",
        "Landroidx/collection/x1;",
        "e",
        "Landroidx/collection/x1;",
        "windowCache",
        "f",
        "windowCacheWithItems",
        "g",
        "previousPassDelta",
        "h",
        "previousPassItemCount",
        "i",
        "hasUpdatedVisibleItemsOnce",
        "value",
        "j",
        "t",
        "()I",
        "prefetchWindowStartLine",
        "s",
        "prefetchWindowEndLine",
        "prefetchWindowStartExtraSpace",
        "prefetchWindowEndExtraSpace",
        "shouldRefillWindow",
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
        "SMAP\nCacheWindowLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CacheWindowLogic.kt\nandroidx/compose/foundation/lazy/layout/CacheWindowLogic\n+ 2 CacheWindowLogic.kt\nandroidx/compose/foundation/lazy/layout/CacheWindowLogicKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 IntObjectMap.kt\nandroidx/collection/MutableIntObjectMap\n+ 5 IntObjectMap.kt\nandroidx/collection/IntObjectMap\n+ 6 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 7 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 8 IntIntMap.kt\nandroidx/collection/IntIntMap\n+ 9 IntSet.kt\nandroidx/collection/IntSet\n*L\n1#1,667:1\n654#2,4:668\n654#2,4:672\n654#2,4:676\n642#2,4:681\n654#2,4:685\n654#2,4:689\n654#2,4:693\n654#2,4:697\n654#2,4:701\n654#2,4:735\n654#2,4:739\n654#2,4:743\n654#2,4:747\n654#2,4:756\n654#2,4:765\n654#2,4:769\n654#2,4:778\n654#2,4:787\n654#2,4:796\n654#2,4:877\n654#2,4:911\n654#2,4:915\n1#3:680\n747#4:705\n749#4:719\n750#4,3:725\n753#4:734\n354#5,6:706\n364#5,3:713\n367#5,2:717\n370#5,6:728\n390#5,3:805\n354#5,6:808\n364#5,3:815\n367#5,9:819\n393#5:828\n390#5,3:853\n354#5,6:856\n364#5,3:863\n367#5,9:867\n393#5:876\n1399#6:712\n1270#6:716\n1399#6:814\n1270#6:818\n1399#6:838\n1270#6:842\n1399#6:862\n1270#6:866\n1399#6:892\n1270#6:896\n35#7,5:720\n35#7,5:751\n35#7,5:760\n35#7,5:773\n35#7,5:782\n35#7,5:791\n35#7,5:800\n35#7,5:899\n395#8,3:829\n359#8,6:832\n369#8,3:839\n372#8,9:843\n398#8:852\n255#9,4:881\n225#9,7:885\n236#9,3:893\n239#9,2:897\n242#9,6:904\n259#9:910\n*S KotlinDebug\n*F\n+ 1 CacheWindowLogic.kt\nandroidx/compose/foundation/lazy/layout/CacheWindowLogic\n*L\n91#1:668,4\n97#1:672,4\n113#1:676,4\n140#1:681,4\n149#1:685,4\n163#1:689,4\n185#1:693,4\n209#1:697,4\n236#1:701,4\n337#1:735,4\n375#1:739,4\n457#1:743,4\n461#1:747,4\n466#1:756,4\n476#1:765,4\n480#1:769,4\n485#1:778,4\n530#1:787,4\n547#1:796,4\n567#1:877,4\n581#1:911,4\n598#1:915,4\n284#1:705\n284#1:719\n284#1:725,3\n284#1:734\n284#1:706,6\n284#1:713,3\n284#1:717,2\n284#1:728,6\n562#1:805,3\n562#1:808,6\n562#1:815,3\n562#1:819,9\n562#1:828\n565#1:853,3\n565#1:856,6\n565#1:863,3\n565#1:867,9\n565#1:876\n284#1:712\n284#1:716\n562#1:814\n562#1:818\n564#1:838\n564#1:842\n565#1:862\n565#1:866\n569#1:892\n569#1:896\n285#1:720,5\n462#1:751,5\n471#1:760,5\n481#1:773,5\n490#1:782,5\n543#1:791,5\n556#1:800,5\n570#1:899,5\n564#1:829,3\n564#1:832,6\n564#1:839,3\n564#1:843,9\n564#1:852\n569#1:881,4\n569#1:885,7\n569#1:893,3\n569#1:897,2\n569#1:904,6\n569#1:910\n*E\n"
    }
.end annotation


# static fields
.field public static final p:I = 0x8


# instance fields
.field private final a:Landroidx/compose/foundation/lazy/layout/b0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Z

.field private final c:Landroidx/collection/a2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/a2<",
            "Ljava/util/List<",
            "Landroidx/compose/foundation/lazy/layout/t1$b;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Landroidx/collection/b2;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final e:Landroidx/collection/x1;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final f:Landroidx/collection/a2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/a2<",
            "Landroidx/compose/foundation/lazy/layout/l;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private g:F

.field private h:I

.field private i:Z

.field private j:I

.field private k:I

.field private l:I

.field private m:I

.field private n:Z

.field private o:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroidx/compose/foundation/lazy/layout/b0;Z)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/lazy/layout/b0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Landroidx/compose/foundation/lazy/layout/i;->a:Landroidx/compose/foundation/lazy/layout/b0;

    .line 3
    iput-boolean p2, p0, Landroidx/compose/foundation/lazy/layout/i;->b:Z

    .line 4
    invoke-static {}, Landroidx/collection/r0;->j()Landroidx/collection/a2;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/foundation/lazy/layout/i;->c:Landroidx/collection/a2;

    .line 5
    invoke-static {}, Landroidx/collection/t0;->k()Landroidx/collection/b2;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/foundation/lazy/layout/i;->d:Landroidx/collection/b2;

    .line 6
    invoke-static {}, Landroidx/collection/i0;->j()Landroidx/collection/x1;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/foundation/lazy/layout/i;->e:Landroidx/collection/x1;

    .line 7
    invoke-static {}, Landroidx/collection/r0;->j()Landroidx/collection/a2;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/foundation/lazy/layout/i;->f:Landroidx/collection/a2;

    const/4 p1, -0x1

    .line 8
    iput p1, p0, Landroidx/compose/foundation/lazy/layout/i;->h:I

    const p1, 0x7fffffff

    .line 9
    iput p1, p0, Landroidx/compose/foundation/lazy/layout/i;->j:I

    const/high16 p1, -0x80000000

    .line 10
    iput p1, p0, Landroidx/compose/foundation/lazy/layout/i;->k:I

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/compose/foundation/lazy/layout/b0;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    const/4 p2, 0x1

    .line 11
    :cond_0
    invoke-direct {p0, p1, p2}, Landroidx/compose/foundation/lazy/layout/i;-><init>(Landroidx/compose/foundation/lazy/layout/b0;Z)V

    return-void
.end method

.method private final C(Landroidx/compose/foundation/lazy/layout/k;Z)V
    .locals 10

    .prologue
    .line 1
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/layout/k;->b()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 7
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/layout/k;->f()I

    .line 10
    move-result v0

    .line 11
    iget-object v1, p0, Landroidx/compose/foundation/lazy/layout/i;->a:Landroidx/compose/foundation/lazy/layout/b0;

    .line 13
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/layout/k;->a()Landroidx/compose/ui/unit/e;

    .line 16
    move-result-object v2

    .line 17
    if-eqz v2, :cond_0

    .line 19
    invoke-interface {v1, v2, v0}, Landroidx/compose/foundation/lazy/layout/b0;->b(Landroidx/compose/ui/unit/e;I)I

    .line 22
    move-result v0

    .line 23
    :goto_0
    move v5, v0

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    const/4 v0, 0x0

    .line 26
    goto :goto_0

    .line 27
    :goto_1
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/layout/k;->h()I

    .line 30
    move-result v3

    .line 31
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/layout/k;->l()I

    .line 34
    move-result v4

    .line 35
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/layout/k;->m()I

    .line 38
    move-result v7

    .line 39
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/layout/k;->n()I

    .line 42
    move-result v6

    .line 43
    const/4 v8, 0x0

    .line 44
    move-object v1, p0

    .line 45
    move-object v2, p1

    .line 46
    move v9, p2

    .line 47
    invoke-direct/range {v1 .. v9}, Landroidx/compose/foundation/lazy/layout/i;->z(Landroidx/compose/foundation/lazy/layout/k;IIIIIFZ)V

    .line 50
    :cond_1
    return-void
.end method

.method private final D(II)V
    .locals 24

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move/from16 v1, p1

    .line 5
    move/from16 v2, p2

    .line 7
    iget-object v3, v0, Landroidx/compose/foundation/lazy/layout/i;->d:Landroidx/collection/b2;

    .line 9
    invoke-virtual {v3}, Landroidx/collection/b2;->K()V

    .line 12
    iget-object v3, v0, Landroidx/compose/foundation/lazy/layout/i;->c:Landroidx/collection/a2;

    .line 14
    iget-object v4, v3, Landroidx/collection/q0;->b:[I

    .line 16
    iget-object v3, v3, Landroidx/collection/q0;->a:[J

    .line 18
    array-length v5, v3

    .line 19
    add-int/lit8 v5, v5, -0x2

    .line 21
    const/4 v10, 0x7

    .line 22
    const-wide v11, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 27
    const/16 v13, 0x8

    .line 29
    const/4 v14, 0x0

    .line 30
    if-ltz v5, :cond_4

    .line 32
    move v15, v14

    .line 33
    const-wide/16 v16, 0x80

    .line 35
    :goto_0
    aget-wide v6, v3, v15

    .line 37
    const-wide/16 v18, 0xff

    .line 39
    not-long v8, v6

    .line 40
    shl-long/2addr v8, v10

    .line 41
    and-long/2addr v8, v6

    .line 42
    and-long/2addr v8, v11

    .line 43
    cmp-long v8, v8, v11

    .line 45
    if-eqz v8, :cond_3

    .line 47
    sub-int v8, v15, v5

    .line 49
    not-int v8, v8

    .line 50
    ushr-int/lit8 v8, v8, 0x1f

    .line 52
    rsub-int/lit8 v8, v8, 0x8

    .line 54
    move v9, v14

    .line 55
    :goto_1
    if-ge v9, v8, :cond_2

    .line 57
    and-long v20, v6, v18

    .line 59
    cmp-long v20, v20, v16

    .line 61
    if-gez v20, :cond_0

    .line 63
    shl-int/lit8 v20, v15, 0x3

    .line 65
    add-int v20, v20, v9

    .line 67
    move/from16 v21, v10

    .line 69
    aget v10, v4, v20

    .line 71
    if-gt v1, v10, :cond_1

    .line 73
    if-gt v10, v2, :cond_1

    .line 75
    move-wide/from16 v22, v11

    .line 77
    iget-object v11, v0, Landroidx/compose/foundation/lazy/layout/i;->d:Landroidx/collection/b2;

    .line 79
    invoke-virtual {v11, v10}, Landroidx/collection/b2;->G(I)Z

    .line 82
    goto :goto_2

    .line 83
    :cond_0
    move/from16 v21, v10

    .line 85
    :cond_1
    move-wide/from16 v22, v11

    .line 87
    :goto_2
    shr-long/2addr v6, v13

    .line 88
    add-int/lit8 v9, v9, 0x1

    .line 90
    move/from16 v10, v21

    .line 92
    move-wide/from16 v11, v22

    .line 94
    goto :goto_1

    .line 95
    :cond_2
    move/from16 v21, v10

    .line 97
    move-wide/from16 v22, v11

    .line 99
    if-ne v8, v13, :cond_5

    .line 101
    goto :goto_3

    .line 102
    :cond_3
    move/from16 v21, v10

    .line 104
    move-wide/from16 v22, v11

    .line 106
    :goto_3
    if-eq v15, v5, :cond_5

    .line 108
    add-int/lit8 v15, v15, 0x1

    .line 110
    move/from16 v10, v21

    .line 112
    move-wide/from16 v11, v22

    .line 114
    goto :goto_0

    .line 115
    :cond_4
    move/from16 v21, v10

    .line 117
    move-wide/from16 v22, v11

    .line 119
    const-wide/16 v16, 0x80

    .line 121
    const-wide/16 v18, 0xff

    .line 123
    :cond_5
    iget-object v3, v0, Landroidx/compose/foundation/lazy/layout/i;->e:Landroidx/collection/x1;

    .line 125
    iget-object v4, v3, Landroidx/collection/h0;->b:[I

    .line 127
    iget-object v3, v3, Landroidx/collection/h0;->a:[J

    .line 129
    array-length v5, v3

    .line 130
    add-int/lit8 v5, v5, -0x2

    .line 132
    if-ltz v5, :cond_9

    .line 134
    move v6, v14

    .line 135
    :goto_4
    aget-wide v7, v3, v6

    .line 137
    not-long v9, v7

    .line 138
    shl-long v9, v9, v21

    .line 140
    and-long/2addr v9, v7

    .line 141
    and-long v9, v9, v22

    .line 143
    cmp-long v9, v9, v22

    .line 145
    if-eqz v9, :cond_8

    .line 147
    sub-int v9, v6, v5

    .line 149
    not-int v9, v9

    .line 150
    ushr-int/lit8 v9, v9, 0x1f

    .line 152
    rsub-int/lit8 v9, v9, 0x8

    .line 154
    move v10, v14

    .line 155
    :goto_5
    if-ge v10, v9, :cond_7

    .line 157
    and-long v11, v7, v18

    .line 159
    cmp-long v11, v11, v16

    .line 161
    if-gez v11, :cond_6

    .line 163
    shl-int/lit8 v11, v6, 0x3

    .line 165
    add-int/2addr v11, v10

    .line 166
    aget v11, v4, v11

    .line 168
    if-gt v1, v11, :cond_6

    .line 170
    if-gt v11, v2, :cond_6

    .line 172
    iget-object v12, v0, Landroidx/compose/foundation/lazy/layout/i;->d:Landroidx/collection/b2;

    .line 174
    invoke-virtual {v12, v11}, Landroidx/collection/b2;->G(I)Z

    .line 177
    :cond_6
    shr-long/2addr v7, v13

    .line 178
    add-int/lit8 v10, v10, 0x1

    .line 180
    goto :goto_5

    .line 181
    :cond_7
    if-ne v9, v13, :cond_9

    .line 183
    :cond_8
    if-eq v6, v5, :cond_9

    .line 185
    add-int/lit8 v6, v6, 0x1

    .line 187
    goto :goto_4

    .line 188
    :cond_9
    iget-object v3, v0, Landroidx/compose/foundation/lazy/layout/i;->f:Landroidx/collection/a2;

    .line 190
    iget-object v4, v3, Landroidx/collection/q0;->b:[I

    .line 192
    iget-object v3, v3, Landroidx/collection/q0;->a:[J

    .line 194
    array-length v5, v3

    .line 195
    add-int/lit8 v5, v5, -0x2

    .line 197
    if-ltz v5, :cond_d

    .line 199
    move v6, v14

    .line 200
    :goto_6
    aget-wide v7, v3, v6

    .line 202
    not-long v9, v7

    .line 203
    shl-long v9, v9, v21

    .line 205
    and-long/2addr v9, v7

    .line 206
    and-long v9, v9, v22

    .line 208
    cmp-long v9, v9, v22

    .line 210
    if-eqz v9, :cond_c

    .line 212
    sub-int v9, v6, v5

    .line 214
    not-int v9, v9

    .line 215
    ushr-int/lit8 v9, v9, 0x1f

    .line 217
    rsub-int/lit8 v9, v9, 0x8

    .line 219
    move v10, v14

    .line 220
    :goto_7
    if-ge v10, v9, :cond_b

    .line 222
    and-long v11, v7, v18

    .line 224
    cmp-long v11, v11, v16

    .line 226
    if-gez v11, :cond_a

    .line 228
    shl-int/lit8 v11, v6, 0x3

    .line 230
    add-int/2addr v11, v10

    .line 231
    aget v11, v4, v11

    .line 233
    if-gt v1, v11, :cond_a

    .line 235
    if-gt v11, v2, :cond_a

    .line 237
    iget-object v12, v0, Landroidx/compose/foundation/lazy/layout/i;->d:Landroidx/collection/b2;

    .line 239
    invoke-virtual {v12, v11}, Landroidx/collection/b2;->G(I)Z

    .line 242
    :cond_a
    shr-long/2addr v7, v13

    .line 243
    add-int/lit8 v10, v10, 0x1

    .line 245
    goto :goto_7

    .line 246
    :cond_b
    if-ne v9, v13, :cond_d

    .line 248
    :cond_c
    if-eq v6, v5, :cond_d

    .line 250
    add-int/lit8 v6, v6, 0x1

    .line 252
    goto :goto_6

    .line 253
    :cond_d
    iget-object v1, v0, Landroidx/compose/foundation/lazy/layout/i;->d:Landroidx/collection/b2;

    .line 255
    iget-object v2, v1, Landroidx/collection/s0;->b:[I

    .line 257
    iget-object v1, v1, Landroidx/collection/s0;->a:[J

    .line 259
    array-length v3, v1

    .line 260
    add-int/lit8 v3, v3, -0x2

    .line 262
    if-ltz v3, :cond_12

    .line 264
    move v4, v14

    .line 265
    :goto_8
    aget-wide v5, v1, v4

    .line 267
    not-long v7, v5

    .line 268
    shl-long v7, v7, v21

    .line 270
    and-long/2addr v7, v5

    .line 271
    and-long v7, v7, v22

    .line 273
    cmp-long v7, v7, v22

    .line 275
    if-eqz v7, :cond_11

    .line 277
    sub-int v7, v4, v3

    .line 279
    not-int v7, v7

    .line 280
    ushr-int/lit8 v7, v7, 0x1f

    .line 282
    rsub-int/lit8 v7, v7, 0x8

    .line 284
    move v8, v14

    .line 285
    :goto_9
    if-ge v8, v7, :cond_10

    .line 287
    and-long v9, v5, v18

    .line 289
    cmp-long v9, v9, v16

    .line 291
    if-gez v9, :cond_f

    .line 293
    shl-int/lit8 v9, v4, 0x3

    .line 295
    add-int/2addr v9, v8

    .line 296
    aget v9, v2, v9

    .line 298
    iget-object v10, v0, Landroidx/compose/foundation/lazy/layout/i;->c:Landroidx/collection/a2;

    .line 300
    invoke-virtual {v10, v9}, Landroidx/collection/a2;->e0(I)Ljava/lang/Object;

    .line 303
    move-result-object v10

    .line 304
    check-cast v10, Ljava/util/List;

    .line 306
    if-eqz v10, :cond_e

    .line 308
    move-object v11, v10

    .line 309
    check-cast v11, Ljava/util/Collection;

    .line 311
    invoke-interface {v11}, Ljava/util/Collection;->size()I

    .line 314
    move-result v11

    .line 315
    move v12, v14

    .line 316
    :goto_a
    if-ge v12, v11, :cond_e

    .line 318
    invoke-interface {v10, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 321
    move-result-object v15

    .line 322
    check-cast v15, Landroidx/compose/foundation/lazy/layout/t1$b;

    .line 324
    invoke-interface {v15}, Landroidx/compose/foundation/lazy/layout/t1$b;->cancel()V

    .line 327
    add-int/lit8 v12, v12, 0x1

    .line 329
    goto :goto_a

    .line 330
    :cond_e
    iget-object v10, v0, Landroidx/compose/foundation/lazy/layout/i;->e:Landroidx/collection/x1;

    .line 332
    invoke-virtual {v10, v9}, Landroidx/collection/x1;->f0(I)V

    .line 335
    iget-object v10, v0, Landroidx/compose/foundation/lazy/layout/i;->f:Landroidx/collection/a2;

    .line 337
    invoke-virtual {v10, v9}, Landroidx/collection/a2;->e0(I)Ljava/lang/Object;

    .line 340
    :cond_f
    shr-long/2addr v5, v13

    .line 341
    add-int/lit8 v8, v8, 0x1

    .line 343
    goto :goto_9

    .line 344
    :cond_10
    if-ne v7, v13, :cond_12

    .line 346
    :cond_11
    if-eq v4, v3, :cond_12

    .line 348
    add-int/lit8 v4, v4, 0x1

    .line 350
    goto :goto_8

    .line 351
    :cond_12
    return-void
.end method

.method private final F(Landroidx/compose/foundation/lazy/layout/k;)V
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/layout/i;->g:F

    .line 3
    invoke-static {v0}, Ljava/lang/Math;->signum(F)F

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    cmpg-float v0, v0, v1

    .line 10
    const/4 v2, -0x1

    .line 11
    if-gtz v0, :cond_0

    .line 13
    iget v0, p0, Landroidx/compose/foundation/lazy/layout/i;->m:I

    .line 15
    if-lez v0, :cond_1

    .line 17
    iget v0, p0, Landroidx/compose/foundation/lazy/layout/i;->k:I

    .line 19
    add-int/lit8 v0, v0, 0x1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget v0, p0, Landroidx/compose/foundation/lazy/layout/i;->g:F

    .line 24
    invoke-static {v0}, Ljava/lang/Math;->signum(F)F

    .line 27
    move-result v0

    .line 28
    cmpl-float v0, v0, v1

    .line 30
    if-lez v0, :cond_1

    .line 32
    iget v0, p0, Landroidx/compose/foundation/lazy/layout/i;->l:I

    .line 34
    if-lez v0, :cond_1

    .line 36
    iget v0, p0, Landroidx/compose/foundation/lazy/layout/i;->j:I

    .line 38
    add-int/lit8 v0, v0, -0x1

    .line 40
    goto :goto_0

    .line 41
    :cond_1
    move v0, v2

    .line 42
    :goto_0
    if-lez v0, :cond_2

    .line 44
    invoke-interface {p1, v0}, Landroidx/compose/foundation/lazy/layout/k;->k(I)I

    .line 47
    move-result v1

    .line 48
    if-eq v1, v2, :cond_2

    .line 50
    invoke-interface {p1, v0}, Landroidx/compose/foundation/lazy/layout/k;->k(I)I

    .line 53
    move-result v1

    .line 54
    iget v2, p0, Landroidx/compose/foundation/lazy/layout/i;->o:I

    .line 56
    if-ge v1, v2, :cond_2

    .line 58
    iget-object v1, p0, Landroidx/compose/foundation/lazy/layout/i;->c:Landroidx/collection/a2;

    .line 60
    new-instance v2, Landroidx/compose/foundation/lazy/layout/h;

    .line 62
    invoke-direct {v2, p0, p1}, Landroidx/compose/foundation/lazy/layout/h;-><init>(Landroidx/compose/foundation/lazy/layout/i;Landroidx/compose/foundation/lazy/layout/k;)V

    .line 65
    invoke-interface {p1, v0, v2}, Landroidx/compose/foundation/lazy/layout/k;->c(ILkotlin/jvm/functions/Function2;)Ljava/util/List;

    .line 68
    move-result-object p1

    .line 69
    invoke-virtual {v1, v0, p1}, Landroidx/collection/a2;->j0(ILjava/lang/Object;)V

    .line 72
    :cond_2
    return-void
.end method

.method private static final G(Landroidx/compose/foundation/lazy/layout/i;Landroidx/compose/foundation/lazy/layout/k;II)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/foundation/lazy/layout/i;->x(Landroidx/compose/foundation/lazy/layout/k;II)V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method private final H()V
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/layout/i;->l:I

    .line 3
    int-to-long v0, v0

    .line 4
    const-string v2, "prefetchWindowStartExtraSpace"

    .line 6
    invoke-static {v2, v0, v1}, Landroidx/compose/ui/util/b;->b(Ljava/lang/String;J)V

    .line 9
    iget v0, p0, Landroidx/compose/foundation/lazy/layout/i;->m:I

    .line 11
    int-to-long v0, v0

    .line 12
    const-string v2, "prefetchWindowEndExtraSpace"

    .line 14
    invoke-static {v2, v0, v1}, Landroidx/compose/ui/util/b;->b(Ljava/lang/String;J)V

    .line 17
    iget v0, p0, Landroidx/compose/foundation/lazy/layout/i;->j:I

    .line 19
    int-to-long v0, v0

    .line 20
    const-string v2, "prefetchWindowStartIndex"

    .line 22
    invoke-static {v2, v0, v1}, Landroidx/compose/ui/util/b;->b(Ljava/lang/String;J)V

    .line 25
    iget v0, p0, Landroidx/compose/foundation/lazy/layout/i;->k:I

    .line 27
    int-to-long v0, v0

    .line 28
    const-string v2, "prefetchWindowEndIndex"

    .line 30
    invoke-static {v2, v0, v1}, Landroidx/compose/ui/util/b;->b(Ljava/lang/String;J)V

    .line 33
    return-void
.end method

.method private final I(IILjava/lang/Object;)Landroidx/compose/foundation/lazy/layout/l;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/i;->f:Landroidx/collection/a2;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/collection/q0;->n(I)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Landroidx/compose/foundation/lazy/layout/l;

    .line 9
    if-eqz p1, :cond_0

    .line 11
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/lazy/layout/l;->d(I)V

    .line 14
    invoke-virtual {p1, p3}, Landroidx/compose/foundation/lazy/layout/l;->c(Ljava/lang/Object;)V

    .line 17
    return-object p1

    .line 18
    :cond_0
    new-instance p1, Landroidx/compose/foundation/lazy/layout/l;

    .line 20
    invoke-direct {p1, p3, p2}, Landroidx/compose/foundation/lazy/layout/l;-><init>(Ljava/lang/Object;I)V

    .line 23
    return-object p1
.end method

.method public static h(Landroidx/compose/foundation/lazy/layout/i;Landroidx/compose/foundation/lazy/layout/k;II)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/foundation/lazy/layout/i;->x(Landroidx/compose/foundation/lazy/layout/k;II)V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method public static i(Landroidx/compose/foundation/lazy/layout/i;Landroidx/compose/foundation/lazy/layout/k;II)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/foundation/lazy/layout/i;->x(Landroidx/compose/foundation/lazy/layout/k;II)V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method public static j(Landroidx/compose/foundation/lazy/layout/i;Landroidx/compose/foundation/lazy/layout/k;II)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/foundation/lazy/layout/i;->x(Landroidx/compose/foundation/lazy/layout/k;II)V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method private final k(II)V
    .locals 2

    .prologue
    .line 1
    sget-boolean v0, Landroidx/compose/foundation/k2;->h:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/i;->f:Landroidx/collection/a2;

    .line 7
    sget-object v1, Landroidx/compose/foundation/lazy/layout/l;->c:Landroidx/compose/foundation/lazy/layout/l$a;

    .line 9
    invoke-direct {p0, p1, p2, v1}, Landroidx/compose/foundation/lazy/layout/i;->I(IILjava/lang/Object;)Landroidx/compose/foundation/lazy/layout/l;

    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v0, p1, v1}, Landroidx/collection/a2;->j0(ILjava/lang/Object;)V

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/i;->e:Landroidx/collection/x1;

    .line 19
    invoke-virtual {v0, p1, p2}, Landroidx/collection/x1;->k0(II)V

    .line 22
    :goto_0
    iget v0, p0, Landroidx/compose/foundation/lazy/layout/i;->k:I

    .line 24
    if-le p1, v0, :cond_1

    .line 26
    iput p1, p0, Landroidx/compose/foundation/lazy/layout/i;->k:I

    .line 28
    iget p1, p0, Landroidx/compose/foundation/lazy/layout/i;->m:I

    .line 30
    sub-int/2addr p1, p2

    .line 31
    iput p1, p0, Landroidx/compose/foundation/lazy/layout/i;->m:I

    .line 33
    return-void

    .line 34
    :cond_1
    iget v0, p0, Landroidx/compose/foundation/lazy/layout/i;->j:I

    .line 36
    if-ge p1, v0, :cond_2

    .line 38
    iput p1, p0, Landroidx/compose/foundation/lazy/layout/i;->j:I

    .line 40
    iget p1, p0, Landroidx/compose/foundation/lazy/layout/i;->l:I

    .line 42
    sub-int/2addr p1, p2

    .line 43
    iput p1, p0, Landroidx/compose/foundation/lazy/layout/i;->l:I

    .line 45
    :cond_2
    return-void
.end method

.method private final l(ILjava/lang/Object;I)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/i;->f:Landroidx/collection/a2;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/collection/q0;->e(I)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 9
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/i;->f:Landroidx/collection/a2;

    .line 11
    invoke-virtual {v0, p1}, Landroidx/collection/q0;->n(I)Ljava/lang/Object;

    .line 14
    move-result-object v0

    .line 15
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 18
    check-cast v0, Landroidx/compose/foundation/lazy/layout/l;

    .line 20
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/layout/l;->b()I

    .line 23
    move-result v0

    .line 24
    iget-object v1, p0, Landroidx/compose/foundation/lazy/layout/i;->f:Landroidx/collection/a2;

    .line 26
    invoke-virtual {v1, p1}, Landroidx/collection/q0;->n(I)Ljava/lang/Object;

    .line 29
    move-result-object v1

    .line 30
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 33
    check-cast v1, Landroidx/compose/foundation/lazy/layout/l;

    .line 35
    invoke-virtual {v1}, Landroidx/compose/foundation/lazy/layout/l;->a()Ljava/lang/Object;

    .line 38
    move-result-object v1

    .line 39
    if-ne v0, p3, :cond_0

    .line 41
    invoke-static {v1, p2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 44
    move-result v0

    .line 45
    if-nez v0, :cond_1

    .line 47
    :cond_0
    const/4 v0, 0x1

    .line 48
    iput-boolean v0, p0, Landroidx/compose/foundation/lazy/layout/i;->n:Z

    .line 50
    :cond_1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/i;->f:Landroidx/collection/a2;

    .line 52
    invoke-direct {p0, p1, p3, p2}, Landroidx/compose/foundation/lazy/layout/i;->I(IILjava/lang/Object;)Landroidx/compose/foundation/lazy/layout/l;

    .line 55
    move-result-object p2

    .line 56
    invoke-virtual {v0, p1, p2}, Landroidx/collection/a2;->j0(ILjava/lang/Object;)V

    .line 59
    iget p2, p0, Landroidx/compose/foundation/lazy/layout/i;->j:I

    .line 61
    invoke-static {p2, p1}, Ljava/lang/Math;->min(II)I

    .line 64
    move-result p2

    .line 65
    iput p2, p0, Landroidx/compose/foundation/lazy/layout/i;->j:I

    .line 67
    iget p2, p0, Landroidx/compose/foundation/lazy/layout/i;->k:I

    .line 69
    invoke-static {p2, p1}, Ljava/lang/Math;->max(II)I

    .line 72
    move-result p2

    .line 73
    iput p2, p0, Landroidx/compose/foundation/lazy/layout/i;->k:I

    .line 75
    iget-object p2, p0, Landroidx/compose/foundation/lazy/layout/i;->c:Landroidx/collection/a2;

    .line 77
    invoke-virtual {p2, p1}, Landroidx/collection/a2;->e0(I)Ljava/lang/Object;

    .line 80
    move-result-object p1

    .line 81
    check-cast p1, Ljava/util/List;

    .line 83
    if-eqz p1, :cond_2

    .line 85
    move-object p2, p1

    .line 86
    check-cast p2, Ljava/util/Collection;

    .line 88
    invoke-interface {p2}, Ljava/util/Collection;->size()I

    .line 91
    move-result p2

    .line 92
    const/4 p3, 0x0

    .line 93
    :goto_0
    if-ge p3, p2, :cond_2

    .line 95
    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 98
    move-result-object v0

    .line 99
    check-cast v0, Landroidx/compose/foundation/lazy/layout/t1$b;

    .line 101
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/layout/t1$b;->cancel()V

    .line 104
    add-int/lit8 p3, p3, 0x1

    .line 106
    goto :goto_0

    .line 107
    :cond_2
    return-void
.end method

.method private final m(II)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/i;->e:Landroidx/collection/x1;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/collection/h0;->e(I)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/i;->e:Landroidx/collection/x1;

    .line 11
    invoke-virtual {v0, p1}, Landroidx/collection/h0;->n(I)I

    .line 14
    move-result v0

    .line 15
    if-eq v0, p2, :cond_0

    .line 17
    const/4 v0, 0x1

    .line 18
    iput-boolean v0, p0, Landroidx/compose/foundation/lazy/layout/i;->n:Z

    .line 20
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/i;->e:Landroidx/collection/x1;

    .line 22
    invoke-virtual {v0, p1, p2}, Landroidx/collection/x1;->k0(II)V

    .line 25
    iget p2, p0, Landroidx/compose/foundation/lazy/layout/i;->j:I

    .line 27
    invoke-static {p2, p1}, Ljava/lang/Math;->min(II)I

    .line 30
    move-result p2

    .line 31
    iput p2, p0, Landroidx/compose/foundation/lazy/layout/i;->j:I

    .line 33
    iget p2, p0, Landroidx/compose/foundation/lazy/layout/i;->k:I

    .line 35
    invoke-static {p2, p1}, Ljava/lang/Math;->max(II)I

    .line 38
    move-result p2

    .line 39
    iput p2, p0, Landroidx/compose/foundation/lazy/layout/i;->k:I

    .line 41
    iget-object p2, p0, Landroidx/compose/foundation/lazy/layout/i;->c:Landroidx/collection/a2;

    .line 43
    invoke-virtual {p2, p1}, Landroidx/collection/a2;->e0(I)Ljava/lang/Object;

    .line 46
    move-result-object p1

    .line 47
    check-cast p1, Ljava/util/List;

    .line 49
    if-eqz p1, :cond_1

    .line 51
    move-object p2, p1

    .line 52
    check-cast p2, Ljava/util/Collection;

    .line 54
    invoke-interface {p2}, Ljava/util/Collection;->size()I

    .line 57
    move-result p2

    .line 58
    const/4 v0, 0x0

    .line 59
    :goto_0
    if-ge v0, p2, :cond_1

    .line 61
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 64
    move-result-object v1

    .line 65
    check-cast v1, Landroidx/compose/foundation/lazy/layout/t1$b;

    .line 67
    invoke-interface {v1}, Landroidx/compose/foundation/lazy/layout/t1$b;->cancel()V

    .line 70
    add-int/lit8 v0, v0, 0x1

    .line 72
    goto :goto_0

    .line 73
    :cond_1
    return-void
.end method

.method private final n(Landroidx/compose/foundation/lazy/layout/k;F)V
    .locals 9

    .prologue
    .line 1
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/layout/k;->b()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 7
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/layout/k;->f()I

    .line 10
    move-result v0

    .line 11
    iget-object v1, p0, Landroidx/compose/foundation/lazy/layout/i;->a:Landroidx/compose/foundation/lazy/layout/b0;

    .line 13
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/layout/k;->a()Landroidx/compose/ui/unit/e;

    .line 16
    move-result-object v2

    .line 17
    if-eqz v2, :cond_0

    .line 19
    invoke-interface {v1, v2, v0}, Landroidx/compose/foundation/lazy/layout/b0;->a(Landroidx/compose/ui/unit/e;I)I

    .line 22
    move-result v0

    .line 23
    :goto_0
    move v6, v0

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    const/4 v0, 0x0

    .line 26
    goto :goto_0

    .line 27
    :goto_1
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/layout/k;->d()I

    .line 30
    move-result v0

    .line 31
    iput v0, p0, Landroidx/compose/foundation/lazy/layout/i;->o:I

    .line 33
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/layout/k;->h()I

    .line 36
    move-result v2

    .line 37
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/layout/k;->l()I

    .line 40
    move-result v3

    .line 41
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/layout/k;->d()I

    .line 44
    move-result v8

    .line 45
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/layout/k;->m()I

    .line 48
    move-result v5

    .line 49
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/layout/k;->n()I

    .line 52
    move-result v4

    .line 53
    move-object v1, p0

    .line 54
    move v7, p2

    .line 55
    invoke-direct/range {v1 .. v8}, Landroidx/compose/foundation/lazy/layout/i;->y(IIIIIFI)V

    .line 58
    :cond_1
    return-void
.end method

.method private final o(Landroidx/compose/foundation/lazy/layout/k;F)V
    .locals 13

    .prologue
    .line 1
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/layout/k;->b()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_2

    .line 7
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/layout/k;->f()I

    .line 10
    move-result v0

    .line 11
    iget-object v1, p0, Landroidx/compose/foundation/lazy/layout/i;->a:Landroidx/compose/foundation/lazy/layout/b0;

    .line 13
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/layout/k;->a()Landroidx/compose/ui/unit/e;

    .line 16
    move-result-object v2

    .line 17
    const/4 v3, 0x0

    .line 18
    if-eqz v2, :cond_0

    .line 20
    invoke-interface {v1, v2, v0}, Landroidx/compose/foundation/lazy/layout/b0;->b(Landroidx/compose/ui/unit/e;I)I

    .line 23
    move-result v0

    .line 24
    move v8, v0

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    move v8, v3

    .line 27
    :goto_0
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/layout/k;->h()I

    .line 30
    move-result v6

    .line 31
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/layout/k;->l()I

    .line 34
    move-result v7

    .line 35
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/layout/k;->m()I

    .line 38
    move-result v10

    .line 39
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/layout/k;->n()I

    .line 42
    move-result v9

    .line 43
    const/4 v0, 0x0

    .line 44
    cmpg-float v0, p2, v0

    .line 46
    if-gtz v0, :cond_1

    .line 48
    const/4 v3, 0x1

    .line 49
    :cond_1
    move-object v4, p0

    .line 50
    move-object v5, p1

    .line 51
    move v11, p2

    .line 52
    move v12, v3

    .line 53
    invoke-direct/range {v4 .. v12}, Landroidx/compose/foundation/lazy/layout/i;->z(Landroidx/compose/foundation/lazy/layout/k;IIIIIFZ)V

    .line 56
    :cond_2
    return-void
.end method

.method private final p(Landroidx/compose/foundation/lazy/layout/k;IZ)I
    .locals 3

    .prologue
    .line 1
    sget-boolean v0, Landroidx/compose/foundation/k2;->h:Z

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_2

    .line 6
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/i;->f:Landroidx/collection/a2;

    .line 8
    invoke-virtual {v0, p2}, Landroidx/collection/q0;->e(I)Z

    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 14
    iget-object p1, p0, Landroidx/compose/foundation/lazy/layout/i;->f:Landroidx/collection/a2;

    .line 16
    invoke-virtual {p1, p2}, Landroidx/collection/q0;->n(I)Ljava/lang/Object;

    .line 19
    move-result-object p1

    .line 20
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 23
    check-cast p1, Landroidx/compose/foundation/lazy/layout/l;

    .line 25
    invoke-virtual {p1}, Landroidx/compose/foundation/lazy/layout/l;->b()I

    .line 28
    move-result p1

    .line 29
    return p1

    .line 30
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/i;->c:Landroidx/collection/a2;

    .line 32
    invoke-virtual {v0, p2}, Landroidx/collection/q0;->e(I)Z

    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_1

    .line 38
    if-eqz p3, :cond_5

    .line 40
    iget-object p1, p0, Landroidx/compose/foundation/lazy/layout/i;->c:Landroidx/collection/a2;

    .line 42
    invoke-virtual {p1, p2}, Landroidx/collection/q0;->n(I)Ljava/lang/Object;

    .line 45
    move-result-object p1

    .line 46
    check-cast p1, Ljava/util/List;

    .line 48
    if-eqz p1, :cond_5

    .line 50
    move-object p2, p1

    .line 51
    check-cast p2, Ljava/util/Collection;

    .line 53
    invoke-interface {p2}, Ljava/util/Collection;->size()I

    .line 56
    move-result p2

    .line 57
    :goto_0
    if-ge v1, p2, :cond_5

    .line 59
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 62
    move-result-object p3

    .line 63
    check-cast p3, Landroidx/compose/foundation/lazy/layout/t1$b;

    .line 65
    invoke-interface {p3}, Landroidx/compose/foundation/lazy/layout/t1$b;->c()V

    .line 68
    add-int/lit8 v1, v1, 0x1

    .line 70
    goto :goto_0

    .line 71
    :cond_1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/i;->c:Landroidx/collection/a2;

    .line 73
    new-instance v2, Landroidx/compose/foundation/lazy/layout/f;

    .line 75
    invoke-direct {v2, p0, p1}, Landroidx/compose/foundation/lazy/layout/f;-><init>(Landroidx/compose/foundation/lazy/layout/i;Landroidx/compose/foundation/lazy/layout/k;)V

    .line 78
    invoke-interface {p1, p2, v2}, Landroidx/compose/foundation/lazy/layout/k;->c(ILkotlin/jvm/functions/Function2;)Ljava/util/List;

    .line 81
    move-result-object p1

    .line 82
    invoke-virtual {v0, p2, p1}, Landroidx/collection/a2;->j0(ILjava/lang/Object;)V

    .line 85
    if-eqz p3, :cond_5

    .line 87
    iget-object p1, p0, Landroidx/compose/foundation/lazy/layout/i;->c:Landroidx/collection/a2;

    .line 89
    invoke-virtual {p1, p2}, Landroidx/collection/q0;->n(I)Ljava/lang/Object;

    .line 92
    move-result-object p1

    .line 93
    check-cast p1, Ljava/util/List;

    .line 95
    if-eqz p1, :cond_5

    .line 97
    move-object p2, p1

    .line 98
    check-cast p2, Ljava/util/Collection;

    .line 100
    invoke-interface {p2}, Ljava/util/Collection;->size()I

    .line 103
    move-result p2

    .line 104
    :goto_1
    if-ge v1, p2, :cond_5

    .line 106
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 109
    move-result-object p3

    .line 110
    check-cast p3, Landroidx/compose/foundation/lazy/layout/t1$b;

    .line 112
    invoke-interface {p3}, Landroidx/compose/foundation/lazy/layout/t1$b;->c()V

    .line 115
    add-int/lit8 v1, v1, 0x1

    .line 117
    goto :goto_1

    .line 118
    :cond_2
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/i;->e:Landroidx/collection/x1;

    .line 120
    invoke-virtual {v0, p2}, Landroidx/collection/h0;->e(I)Z

    .line 123
    move-result v0

    .line 124
    if-eqz v0, :cond_3

    .line 126
    iget-object p1, p0, Landroidx/compose/foundation/lazy/layout/i;->e:Landroidx/collection/x1;

    .line 128
    invoke-virtual {p1, p2}, Landroidx/collection/h0;->n(I)I

    .line 131
    move-result p1

    .line 132
    return p1

    .line 133
    :cond_3
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/i;->c:Landroidx/collection/a2;

    .line 135
    invoke-virtual {v0, p2}, Landroidx/collection/q0;->e(I)Z

    .line 138
    move-result v0

    .line 139
    if-eqz v0, :cond_4

    .line 141
    if-eqz p3, :cond_5

    .line 143
    iget-object p1, p0, Landroidx/compose/foundation/lazy/layout/i;->c:Landroidx/collection/a2;

    .line 145
    invoke-virtual {p1, p2}, Landroidx/collection/q0;->n(I)Ljava/lang/Object;

    .line 148
    move-result-object p1

    .line 149
    check-cast p1, Ljava/util/List;

    .line 151
    if-eqz p1, :cond_5

    .line 153
    move-object p2, p1

    .line 154
    check-cast p2, Ljava/util/Collection;

    .line 156
    invoke-interface {p2}, Ljava/util/Collection;->size()I

    .line 159
    move-result p2

    .line 160
    :goto_2
    if-ge v1, p2, :cond_5

    .line 162
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 165
    move-result-object p3

    .line 166
    check-cast p3, Landroidx/compose/foundation/lazy/layout/t1$b;

    .line 168
    invoke-interface {p3}, Landroidx/compose/foundation/lazy/layout/t1$b;->c()V

    .line 171
    add-int/lit8 v1, v1, 0x1

    .line 173
    goto :goto_2

    .line 174
    :cond_4
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/i;->c:Landroidx/collection/a2;

    .line 176
    new-instance v2, Landroidx/compose/foundation/lazy/layout/g;

    .line 178
    invoke-direct {v2, p0, p1}, Landroidx/compose/foundation/lazy/layout/g;-><init>(Landroidx/compose/foundation/lazy/layout/i;Landroidx/compose/foundation/lazy/layout/k;)V

    .line 181
    invoke-interface {p1, p2, v2}, Landroidx/compose/foundation/lazy/layout/k;->c(ILkotlin/jvm/functions/Function2;)Ljava/util/List;

    .line 184
    move-result-object p1

    .line 185
    invoke-virtual {v0, p2, p1}, Landroidx/collection/a2;->j0(ILjava/lang/Object;)V

    .line 188
    if-eqz p3, :cond_5

    .line 190
    iget-object p1, p0, Landroidx/compose/foundation/lazy/layout/i;->c:Landroidx/collection/a2;

    .line 192
    invoke-virtual {p1, p2}, Landroidx/collection/q0;->n(I)Ljava/lang/Object;

    .line 195
    move-result-object p1

    .line 196
    check-cast p1, Ljava/util/List;

    .line 198
    if-eqz p1, :cond_5

    .line 200
    move-object p2, p1

    .line 201
    check-cast p2, Ljava/util/Collection;

    .line 203
    invoke-interface {p2}, Ljava/util/Collection;->size()I

    .line 206
    move-result p2

    .line 207
    :goto_3
    if-ge v1, p2, :cond_5

    .line 209
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 212
    move-result-object p3

    .line 213
    check-cast p3, Landroidx/compose/foundation/lazy/layout/t1$b;

    .line 215
    invoke-interface {p3}, Landroidx/compose/foundation/lazy/layout/t1$b;->c()V

    .line 218
    add-int/lit8 v1, v1, 0x1

    .line 220
    goto :goto_3

    .line 221
    :cond_5
    const/4 p1, -0x1

    .line 222
    return p1
.end method

.method private static final q(Landroidx/compose/foundation/lazy/layout/i;Landroidx/compose/foundation/lazy/layout/k;II)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/foundation/lazy/layout/i;->x(Landroidx/compose/foundation/lazy/layout/k;II)V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method private static final r(Landroidx/compose/foundation/lazy/layout/i;Landroidx/compose/foundation/lazy/layout/k;II)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/foundation/lazy/layout/i;->x(Landroidx/compose/foundation/lazy/layout/k;II)V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method private final v(Landroidx/compose/foundation/lazy/layout/k;)V
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/compose/foundation/lazy/layout/i;->n:Z

    .line 4
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/layout/k;->b()Z

    .line 7
    move-result v1

    .line 8
    if-eqz v1, :cond_4

    .line 10
    iget v1, p0, Landroidx/compose/foundation/lazy/layout/i;->j:I

    .line 12
    const/4 v2, 0x0

    .line 13
    if-gez v1, :cond_0

    .line 15
    move v1, v2

    .line 16
    :cond_0
    iput v1, p0, Landroidx/compose/foundation/lazy/layout/i;->j:I

    .line 18
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/layout/k;->g()I

    .line 21
    move-result v1

    .line 22
    const/4 v3, -0x1

    .line 23
    if-eq v1, v3, :cond_2

    .line 25
    iget v3, p0, Landroidx/compose/foundation/lazy/layout/i;->k:I

    .line 27
    if-le v3, v1, :cond_1

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    move v1, v3

    .line 31
    :goto_0
    iput v1, p0, Landroidx/compose/foundation/lazy/layout/i;->k:I

    .line 33
    :cond_2
    iget v1, p0, Landroidx/compose/foundation/lazy/layout/i;->g:F

    .line 35
    const/4 v3, 0x0

    .line 36
    cmpg-float v1, v1, v3

    .line 38
    if-gtz v1, :cond_3

    .line 40
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/layout/k;->l()I

    .line 43
    move-result p1

    .line 44
    iget v1, p0, Landroidx/compose/foundation/lazy/layout/i;->o:I

    .line 46
    sub-int/2addr v1, v0

    .line 47
    invoke-direct {p0, p1, v1}, Landroidx/compose/foundation/lazy/layout/i;->D(II)V

    .line 50
    return-void

    .line 51
    :cond_3
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/layout/k;->h()I

    .line 54
    move-result p1

    .line 55
    invoke-direct {p0, v2, p1}, Landroidx/compose/foundation/lazy/layout/i;->D(II)V

    .line 58
    :cond_4
    return-void
.end method

.method private final w(Landroidx/compose/foundation/lazy/layout/k;)V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/compose/foundation/lazy/layout/i;->n:Z

    .line 4
    iget v1, p0, Landroidx/compose/foundation/lazy/layout/i;->j:I

    .line 6
    if-gez v1, :cond_0

    .line 8
    const/4 v1, 0x0

    .line 9
    :cond_0
    iput v1, p0, Landroidx/compose/foundation/lazy/layout/i;->j:I

    .line 11
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/layout/k;->g()I

    .line 14
    move-result p1

    .line 15
    const/4 v1, -0x1

    .line 16
    if-eq p1, v1, :cond_2

    .line 18
    iget v1, p0, Landroidx/compose/foundation/lazy/layout/i;->k:I

    .line 20
    if-le v1, p1, :cond_1

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    move p1, v1

    .line 24
    :goto_0
    iput p1, p0, Landroidx/compose/foundation/lazy/layout/i;->k:I

    .line 26
    :cond_2
    iget p1, p0, Landroidx/compose/foundation/lazy/layout/i;->k:I

    .line 28
    iget v1, p0, Landroidx/compose/foundation/lazy/layout/i;->o:I

    .line 30
    sub-int/2addr v1, v0

    .line 31
    invoke-direct {p0, p1, v1}, Landroidx/compose/foundation/lazy/layout/i;->D(II)V

    .line 34
    return-void
.end method

.method private final x(Landroidx/compose/foundation/lazy/layout/k;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p2, p3}, Landroidx/compose/foundation/lazy/layout/i;->k(II)V

    .line 4
    invoke-direct {p0, p1}, Landroidx/compose/foundation/lazy/layout/i;->F(Landroidx/compose/foundation/lazy/layout/k;)V

    .line 7
    invoke-direct {p0}, Landroidx/compose/foundation/lazy/layout/i;->H()V

    .line 10
    return-void
.end method

.method private final y(IIIIIFI)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    cmpg-float p6, p6, v0

    .line 4
    if-gtz p6, :cond_2

    .line 6
    sub-int/2addr p5, p4

    .line 7
    iput p5, p0, Landroidx/compose/foundation/lazy/layout/i;->l:I

    .line 9
    iput p1, p0, Landroidx/compose/foundation/lazy/layout/i;->j:I

    .line 11
    :goto_0
    iget p1, p0, Landroidx/compose/foundation/lazy/layout/i;->l:I

    .line 13
    if-lez p1, :cond_1

    .line 15
    iget p1, p0, Landroidx/compose/foundation/lazy/layout/i;->j:I

    .line 17
    if-lez p1, :cond_1

    .line 19
    sget-boolean p2, Landroidx/compose/foundation/k2;->h:Z

    .line 21
    if-eqz p2, :cond_0

    .line 23
    iget-object p2, p0, Landroidx/compose/foundation/lazy/layout/i;->f:Landroidx/collection/a2;

    .line 25
    add-int/lit8 p1, p1, -0x1

    .line 27
    invoke-virtual {p2, p1}, Landroidx/collection/q0;->e(I)Z

    .line 30
    move-result p1

    .line 31
    if-eqz p1, :cond_1

    .line 33
    iget-object p1, p0, Landroidx/compose/foundation/lazy/layout/i;->f:Landroidx/collection/a2;

    .line 35
    iget p2, p0, Landroidx/compose/foundation/lazy/layout/i;->j:I

    .line 37
    add-int/lit8 p2, p2, -0x1

    .line 39
    invoke-virtual {p1, p2}, Landroidx/collection/q0;->n(I)Ljava/lang/Object;

    .line 42
    move-result-object p1

    .line 43
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 46
    check-cast p1, Landroidx/compose/foundation/lazy/layout/l;

    .line 48
    invoke-virtual {p1}, Landroidx/compose/foundation/lazy/layout/l;->b()I

    .line 51
    move-result p1

    .line 52
    goto :goto_1

    .line 53
    :cond_0
    iget-object p2, p0, Landroidx/compose/foundation/lazy/layout/i;->e:Landroidx/collection/x1;

    .line 55
    add-int/lit8 p1, p1, -0x1

    .line 57
    invoke-virtual {p2, p1}, Landroidx/collection/h0;->e(I)Z

    .line 60
    move-result p1

    .line 61
    if-eqz p1, :cond_1

    .line 63
    iget-object p1, p0, Landroidx/compose/foundation/lazy/layout/i;->e:Landroidx/collection/x1;

    .line 65
    iget p2, p0, Landroidx/compose/foundation/lazy/layout/i;->j:I

    .line 67
    add-int/lit8 p2, p2, -0x1

    .line 69
    invoke-virtual {p1, p2}, Landroidx/collection/h0;->n(I)I

    .line 72
    move-result p1

    .line 73
    :goto_1
    iget p2, p0, Landroidx/compose/foundation/lazy/layout/i;->j:I

    .line 75
    add-int/lit8 p2, p2, -0x1

    .line 77
    iput p2, p0, Landroidx/compose/foundation/lazy/layout/i;->j:I

    .line 79
    iget p2, p0, Landroidx/compose/foundation/lazy/layout/i;->l:I

    .line 81
    sub-int/2addr p2, p1

    .line 82
    iput p2, p0, Landroidx/compose/foundation/lazy/layout/i;->l:I

    .line 84
    goto :goto_0

    .line 85
    :cond_1
    iget p1, p0, Landroidx/compose/foundation/lazy/layout/i;->j:I

    .line 87
    add-int/lit8 p1, p1, -0x1

    .line 89
    const/4 p2, 0x0

    .line 90
    invoke-direct {p0, p2, p1}, Landroidx/compose/foundation/lazy/layout/i;->D(II)V

    .line 93
    return-void

    .line 94
    :cond_2
    sub-int/2addr p5, p3

    .line 95
    iput p5, p0, Landroidx/compose/foundation/lazy/layout/i;->m:I

    .line 97
    iput p2, p0, Landroidx/compose/foundation/lazy/layout/i;->k:I

    .line 99
    :goto_2
    iget p1, p0, Landroidx/compose/foundation/lazy/layout/i;->m:I

    .line 101
    if-lez p1, :cond_4

    .line 103
    iget p1, p0, Landroidx/compose/foundation/lazy/layout/i;->k:I

    .line 105
    add-int/lit8 p2, p7, -0x1

    .line 107
    if-ge p1, p2, :cond_4

    .line 109
    sget-boolean p2, Landroidx/compose/foundation/k2;->h:Z

    .line 111
    if-eqz p2, :cond_3

    .line 113
    iget-object p2, p0, Landroidx/compose/foundation/lazy/layout/i;->f:Landroidx/collection/a2;

    .line 115
    add-int/lit8 p1, p1, 0x1

    .line 117
    invoke-virtual {p2, p1}, Landroidx/collection/q0;->e(I)Z

    .line 120
    move-result p1

    .line 121
    if-eqz p1, :cond_4

    .line 123
    iget-object p1, p0, Landroidx/compose/foundation/lazy/layout/i;->f:Landroidx/collection/a2;

    .line 125
    iget p2, p0, Landroidx/compose/foundation/lazy/layout/i;->k:I

    .line 127
    add-int/lit8 p2, p2, 0x1

    .line 129
    invoke-virtual {p1, p2}, Landroidx/collection/q0;->n(I)Ljava/lang/Object;

    .line 132
    move-result-object p1

    .line 133
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 136
    check-cast p1, Landroidx/compose/foundation/lazy/layout/l;

    .line 138
    invoke-virtual {p1}, Landroidx/compose/foundation/lazy/layout/l;->b()I

    .line 141
    move-result p1

    .line 142
    goto :goto_3

    .line 143
    :cond_3
    iget-object p2, p0, Landroidx/compose/foundation/lazy/layout/i;->e:Landroidx/collection/x1;

    .line 145
    add-int/lit8 p1, p1, 0x1

    .line 147
    invoke-virtual {p2, p1}, Landroidx/collection/h0;->e(I)Z

    .line 150
    move-result p1

    .line 151
    if-eqz p1, :cond_4

    .line 153
    iget-object p1, p0, Landroidx/compose/foundation/lazy/layout/i;->e:Landroidx/collection/x1;

    .line 155
    iget p2, p0, Landroidx/compose/foundation/lazy/layout/i;->k:I

    .line 157
    add-int/lit8 p2, p2, 0x1

    .line 159
    invoke-virtual {p1, p2}, Landroidx/collection/h0;->n(I)I

    .line 162
    move-result p1

    .line 163
    :goto_3
    iget p2, p0, Landroidx/compose/foundation/lazy/layout/i;->k:I

    .line 165
    add-int/lit8 p2, p2, 0x1

    .line 167
    iput p2, p0, Landroidx/compose/foundation/lazy/layout/i;->k:I

    .line 169
    iget p2, p0, Landroidx/compose/foundation/lazy/layout/i;->m:I

    .line 171
    sub-int/2addr p2, p1

    .line 172
    iput p2, p0, Landroidx/compose/foundation/lazy/layout/i;->m:I

    .line 174
    goto :goto_2

    .line 175
    :cond_4
    iget p1, p0, Landroidx/compose/foundation/lazy/layout/i;->k:I

    .line 177
    add-int/lit8 p1, p1, 0x1

    .line 179
    add-int/lit8 p7, p7, -0x1

    .line 181
    invoke-direct {p0, p1, p7}, Landroidx/compose/foundation/lazy/layout/i;->D(II)V

    .line 184
    return-void
.end method

.method private final z(Landroidx/compose/foundation/lazy/layout/k;IIIIIFZ)V
    .locals 5

    .prologue
    .line 1
    invoke-static {p7}, Ljava/lang/Math;->signum(F)F

    .line 4
    move-result v0

    .line 5
    iget v1, p0, Landroidx/compose/foundation/lazy/layout/i;->g:F

    .line 7
    invoke-static {v1}, Ljava/lang/Math;->signum(F)F

    .line 10
    move-result v1

    .line 11
    cmpg-float v0, v0, v1

    .line 13
    const/4 v1, 0x0

    .line 14
    const/4 v2, 0x1

    .line 15
    if-nez v0, :cond_0

    .line 17
    move v0, v2

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move v0, v1

    .line 20
    :goto_0
    const/4 v3, 0x0

    .line 21
    const/4 v4, -0x1

    .line 22
    if-eqz p8, :cond_6

    .line 24
    if-eqz v0, :cond_3

    .line 26
    iget-boolean p2, p0, Landroidx/compose/foundation/lazy/layout/i;->n:Z

    .line 28
    if-eqz p2, :cond_1

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    iget p2, p0, Landroidx/compose/foundation/lazy/layout/i;->m:I

    .line 33
    invoke-static {p7}, Ljava/lang/Math;->abs(F)F

    .line 36
    move-result p6

    .line 37
    invoke-static {p6}, Lkotlin/math/MathKt;->L0(F)I

    .line 40
    move-result p6

    .line 41
    add-int/2addr p6, p2

    .line 42
    sub-int/2addr p4, p5

    .line 43
    if-le p6, p4, :cond_2

    .line 45
    move p6, p4

    .line 46
    :cond_2
    iput p6, p0, Landroidx/compose/foundation/lazy/layout/i;->m:I

    .line 48
    goto :goto_2

    .line 49
    :cond_3
    :goto_1
    sub-int/2addr p4, p5

    .line 50
    iput p4, p0, Landroidx/compose/foundation/lazy/layout/i;->m:I

    .line 52
    iput p3, p0, Landroidx/compose/foundation/lazy/layout/i;->k:I

    .line 54
    :goto_2
    iget p2, p0, Landroidx/compose/foundation/lazy/layout/i;->m:I

    .line 56
    if-lez p2, :cond_c

    .line 58
    iget p2, p0, Landroidx/compose/foundation/lazy/layout/i;->k:I

    .line 60
    invoke-interface {p1, p2}, Landroidx/compose/foundation/lazy/layout/k;->k(I)I

    .line 63
    move-result p2

    .line 64
    if-eq p2, v4, :cond_c

    .line 66
    iget p2, p0, Landroidx/compose/foundation/lazy/layout/i;->k:I

    .line 68
    invoke-interface {p1, p2}, Landroidx/compose/foundation/lazy/layout/k;->k(I)I

    .line 71
    move-result p2

    .line 72
    iget p4, p0, Landroidx/compose/foundation/lazy/layout/i;->o:I

    .line 74
    sub-int/2addr p4, v2

    .line 75
    if-ge p2, p4, :cond_c

    .line 77
    sget-boolean p2, Landroidx/compose/foundation/k2;->h:Z

    .line 79
    if-eqz p2, :cond_4

    .line 81
    cmpg-float p2, p7, v3

    .line 83
    if-nez p2, :cond_4

    .line 85
    move p2, v1

    .line 86
    goto :goto_3

    .line 87
    :cond_4
    move p2, v2

    .line 88
    :goto_3
    iget p4, p0, Landroidx/compose/foundation/lazy/layout/i;->k:I

    .line 90
    add-int/2addr p4, v2

    .line 91
    add-int/lit8 p6, p3, 0x1

    .line 93
    if-ne p4, p6, :cond_5

    .line 95
    if-eqz p2, :cond_5

    .line 97
    invoke-static {p7}, Ljava/lang/Math;->abs(F)F

    .line 100
    move-result p2

    .line 101
    int-to-float p4, p5

    .line 102
    cmpl-float p2, p2, p4

    .line 104
    if-ltz p2, :cond_5

    .line 106
    move p2, v2

    .line 107
    goto :goto_4

    .line 108
    :cond_5
    move p2, v1

    .line 109
    :goto_4
    iget p4, p0, Landroidx/compose/foundation/lazy/layout/i;->k:I

    .line 111
    add-int/2addr p4, v2

    .line 112
    invoke-direct {p0, p1, p4, p2}, Landroidx/compose/foundation/lazy/layout/i;->p(Landroidx/compose/foundation/lazy/layout/k;IZ)I

    .line 115
    move-result p2

    .line 116
    if-eq p2, v4, :cond_c

    .line 118
    iget p4, p0, Landroidx/compose/foundation/lazy/layout/i;->k:I

    .line 120
    add-int/2addr p4, v2

    .line 121
    iput p4, p0, Landroidx/compose/foundation/lazy/layout/i;->k:I

    .line 123
    iget p4, p0, Landroidx/compose/foundation/lazy/layout/i;->m:I

    .line 125
    sub-int/2addr p4, p2

    .line 126
    iput p4, p0, Landroidx/compose/foundation/lazy/layout/i;->m:I

    .line 128
    goto :goto_2

    .line 129
    :cond_6
    if-eqz v0, :cond_9

    .line 131
    iget-boolean p3, p0, Landroidx/compose/foundation/lazy/layout/i;->n:Z

    .line 133
    if-eqz p3, :cond_7

    .line 135
    goto :goto_5

    .line 136
    :cond_7
    iget p3, p0, Landroidx/compose/foundation/lazy/layout/i;->l:I

    .line 138
    invoke-static {p7}, Ljava/lang/Math;->abs(F)F

    .line 141
    move-result p5

    .line 142
    invoke-static {p5}, Lkotlin/math/MathKt;->L0(F)I

    .line 145
    move-result p5

    .line 146
    add-int/2addr p5, p3

    .line 147
    sub-int/2addr p4, p6

    .line 148
    if-le p5, p4, :cond_8

    .line 150
    move p5, p4

    .line 151
    :cond_8
    iput p5, p0, Landroidx/compose/foundation/lazy/layout/i;->l:I

    .line 153
    goto :goto_6

    .line 154
    :cond_9
    :goto_5
    sub-int/2addr p4, p6

    .line 155
    iput p4, p0, Landroidx/compose/foundation/lazy/layout/i;->l:I

    .line 157
    iput p2, p0, Landroidx/compose/foundation/lazy/layout/i;->j:I

    .line 159
    :goto_6
    iget p3, p0, Landroidx/compose/foundation/lazy/layout/i;->l:I

    .line 161
    if-lez p3, :cond_c

    .line 163
    iget p3, p0, Landroidx/compose/foundation/lazy/layout/i;->j:I

    .line 165
    if-lez p3, :cond_c

    .line 167
    sget-boolean p4, Landroidx/compose/foundation/k2;->h:Z

    .line 169
    if-eqz p4, :cond_a

    .line 171
    cmpg-float p4, p7, v3

    .line 173
    if-nez p4, :cond_a

    .line 175
    move p4, v1

    .line 176
    goto :goto_7

    .line 177
    :cond_a
    move p4, v2

    .line 178
    :goto_7
    add-int/lit8 p3, p3, -0x1

    .line 180
    add-int/lit8 p5, p2, -0x1

    .line 182
    if-ne p3, p5, :cond_b

    .line 184
    if-eqz p4, :cond_b

    .line 186
    invoke-static {p7}, Ljava/lang/Math;->abs(F)F

    .line 189
    move-result p3

    .line 190
    int-to-float p4, p6

    .line 191
    cmpl-float p3, p3, p4

    .line 193
    if-ltz p3, :cond_b

    .line 195
    move p3, v2

    .line 196
    goto :goto_8

    .line 197
    :cond_b
    move p3, v1

    .line 198
    :goto_8
    iget p4, p0, Landroidx/compose/foundation/lazy/layout/i;->j:I

    .line 200
    sub-int/2addr p4, v2

    .line 201
    invoke-direct {p0, p1, p4, p3}, Landroidx/compose/foundation/lazy/layout/i;->p(Landroidx/compose/foundation/lazy/layout/k;IZ)I

    .line 204
    move-result p3

    .line 205
    if-eq p3, v4, :cond_c

    .line 207
    iget p4, p0, Landroidx/compose/foundation/lazy/layout/i;->j:I

    .line 209
    add-int/2addr p4, v4

    .line 210
    iput p4, p0, Landroidx/compose/foundation/lazy/layout/i;->j:I

    .line 212
    iget p4, p0, Landroidx/compose/foundation/lazy/layout/i;->l:I

    .line 214
    sub-int/2addr p4, p3

    .line 215
    iput p4, p0, Landroidx/compose/foundation/lazy/layout/i;->l:I

    .line 217
    goto :goto_6

    .line 218
    :cond_c
    return-void
.end method


# virtual methods
.method public final A(Landroidx/compose/foundation/lazy/layout/k;F)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/lazy/layout/k;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/lazy/layout/i;->H()V

    .line 4
    invoke-direct {p0, p1, p2}, Landroidx/compose/foundation/lazy/layout/i;->n(Landroidx/compose/foundation/lazy/layout/k;F)V

    .line 7
    invoke-direct {p0, p1, p2}, Landroidx/compose/foundation/lazy/layout/i;->o(Landroidx/compose/foundation/lazy/layout/k;F)V

    .line 10
    iput p2, p0, Landroidx/compose/foundation/lazy/layout/i;->g:F

    .line 12
    invoke-direct {p0}, Landroidx/compose/foundation/lazy/layout/i;->H()V

    .line 15
    return-void
.end method

.method public final B(Landroidx/compose/foundation/lazy/layout/k;)V
    .locals 9
    .param p1    # Landroidx/compose/foundation/lazy/layout/k;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/lazy/layout/i;->i:Z

    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    if-nez v0, :cond_2

    .line 7
    iget-boolean v0, p0, Landroidx/compose/foundation/lazy/layout/i;->b:Z

    .line 9
    if-eqz v0, :cond_2

    .line 11
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/i;->a:Landroidx/compose/foundation/lazy/layout/b0;

    .line 13
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/layout/k;->a()Landroidx/compose/ui/unit/e;

    .line 16
    move-result-object v3

    .line 17
    if-eqz v3, :cond_0

    .line 19
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/layout/k;->f()I

    .line 22
    move-result v4

    .line 23
    invoke-interface {v0, v3, v4}, Landroidx/compose/foundation/lazy/layout/b0;->b(Landroidx/compose/ui/unit/e;I)I

    .line 26
    move-result v0

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    move v0, v2

    .line 29
    :goto_0
    if-eqz v0, :cond_1

    .line 31
    iput-boolean v1, p0, Landroidx/compose/foundation/lazy/layout/i;->n:Z

    .line 33
    :cond_1
    iput-boolean v1, p0, Landroidx/compose/foundation/lazy/layout/i;->i:Z

    .line 35
    :cond_2
    iget v0, p0, Landroidx/compose/foundation/lazy/layout/i;->h:I

    .line 37
    const/4 v3, -0x1

    .line 38
    if-eq v0, v3, :cond_4

    .line 40
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/layout/k;->d()I

    .line 43
    move-result v4

    .line 44
    if-eq v0, v4, :cond_4

    .line 46
    sget-boolean v0, Landroidx/compose/foundation/k2;->h:Z

    .line 48
    if-eqz v0, :cond_3

    .line 50
    invoke-direct {p0, p1}, Landroidx/compose/foundation/lazy/layout/i;->v(Landroidx/compose/foundation/lazy/layout/k;)V

    .line 53
    goto :goto_1

    .line 54
    :cond_3
    invoke-direct {p0, p1}, Landroidx/compose/foundation/lazy/layout/i;->w(Landroidx/compose/foundation/lazy/layout/k;)V

    .line 57
    :cond_4
    :goto_1
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/layout/k;->d()I

    .line 60
    move-result v0

    .line 61
    iput v0, p0, Landroidx/compose/foundation/lazy/layout/i;->o:I

    .line 63
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/layout/k;->b()Z

    .line 66
    move-result v0

    .line 67
    if-eqz v0, :cond_9

    .line 69
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/layout/k;->j()I

    .line 72
    move-result v0

    .line 73
    move v4, v2

    .line 74
    :goto_2
    if-ge v4, v0, :cond_7

    .line 76
    invoke-interface {p1, v4}, Landroidx/compose/foundation/lazy/layout/k;->i(I)I

    .line 79
    move-result v5

    .line 80
    invoke-interface {p1, v4}, Landroidx/compose/foundation/lazy/layout/k;->o(I)Ljava/lang/Object;

    .line 83
    move-result-object v6

    .line 84
    invoke-interface {p1, v4}, Landroidx/compose/foundation/lazy/layout/k;->e(I)I

    .line 87
    move-result v7

    .line 88
    sget-boolean v8, Landroidx/compose/foundation/k2;->h:Z

    .line 90
    if-eqz v8, :cond_5

    .line 92
    if-eq v5, v3, :cond_6

    .line 94
    invoke-direct {p0, v5, v6, v7}, Landroidx/compose/foundation/lazy/layout/i;->l(ILjava/lang/Object;I)V

    .line 97
    goto :goto_3

    .line 98
    :cond_5
    if-eq v5, v3, :cond_6

    .line 100
    invoke-direct {p0, v5, v7}, Landroidx/compose/foundation/lazy/layout/i;->m(II)V

    .line 103
    :cond_6
    :goto_3
    add-int/lit8 v4, v4, 0x1

    .line 105
    goto :goto_2

    .line 106
    :cond_7
    iget-boolean v0, p0, Landroidx/compose/foundation/lazy/layout/i;->n:Z

    .line 108
    if-eqz v0, :cond_a

    .line 110
    iget v0, p0, Landroidx/compose/foundation/lazy/layout/i;->g:F

    .line 112
    const/4 v3, 0x0

    .line 113
    cmpg-float v0, v0, v3

    .line 115
    if-gtz v0, :cond_8

    .line 117
    goto :goto_4

    .line 118
    :cond_8
    move v1, v2

    .line 119
    :goto_4
    invoke-direct {p0, p1, v1}, Landroidx/compose/foundation/lazy/layout/i;->C(Landroidx/compose/foundation/lazy/layout/k;Z)V

    .line 122
    iput-boolean v2, p0, Landroidx/compose/foundation/lazy/layout/i;->n:Z

    .line 124
    goto :goto_5

    .line 125
    :cond_9
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/layout/i;->E()V

    .line 128
    :cond_a
    :goto_5
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/layout/k;->d()I

    .line 131
    move-result p1

    .line 132
    iput p1, p0, Landroidx/compose/foundation/lazy/layout/i;->h:I

    .line 134
    return-void
.end method

.method public final E()V
    .locals 15

    .prologue
    .line 1
    const v0, 0x7fffffff

    .line 4
    iput v0, p0, Landroidx/compose/foundation/lazy/layout/i;->j:I

    .line 6
    const/high16 v0, -0x80000000

    .line 8
    iput v0, p0, Landroidx/compose/foundation/lazy/layout/i;->k:I

    .line 10
    const/4 v0, 0x0

    .line 11
    iput v0, p0, Landroidx/compose/foundation/lazy/layout/i;->l:I

    .line 13
    iput v0, p0, Landroidx/compose/foundation/lazy/layout/i;->m:I

    .line 15
    iput-boolean v0, p0, Landroidx/compose/foundation/lazy/layout/i;->n:Z

    .line 17
    iget-object v1, p0, Landroidx/compose/foundation/lazy/layout/i;->e:Landroidx/collection/x1;

    .line 19
    invoke-virtual {v1}, Landroidx/collection/x1;->P()V

    .line 22
    iget-object v1, p0, Landroidx/compose/foundation/lazy/layout/i;->f:Landroidx/collection/a2;

    .line 24
    invoke-virtual {v1}, Landroidx/collection/a2;->P()V

    .line 27
    iget-object v1, p0, Landroidx/compose/foundation/lazy/layout/i;->c:Landroidx/collection/a2;

    .line 29
    iget-object v2, v1, Landroidx/collection/q0;->a:[J

    .line 31
    array-length v3, v2

    .line 32
    add-int/lit8 v3, v3, -0x2

    .line 34
    if-ltz v3, :cond_4

    .line 36
    move v4, v0

    .line 37
    :goto_0
    aget-wide v5, v2, v4

    .line 39
    not-long v7, v5

    .line 40
    const/4 v9, 0x7

    .line 41
    shl-long/2addr v7, v9

    .line 42
    and-long/2addr v7, v5

    .line 43
    const-wide v9, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 48
    and-long/2addr v7, v9

    .line 49
    cmp-long v7, v7, v9

    .line 51
    if-eqz v7, :cond_3

    .line 53
    sub-int v7, v4, v3

    .line 55
    not-int v7, v7

    .line 56
    ushr-int/lit8 v7, v7, 0x1f

    .line 58
    const/16 v8, 0x8

    .line 60
    rsub-int/lit8 v7, v7, 0x8

    .line 62
    move v9, v0

    .line 63
    :goto_1
    if-ge v9, v7, :cond_2

    .line 65
    const-wide/16 v10, 0xff

    .line 67
    and-long/2addr v10, v5

    .line 68
    const-wide/16 v12, 0x80

    .line 70
    cmp-long v10, v10, v12

    .line 72
    if-gez v10, :cond_1

    .line 74
    shl-int/lit8 v10, v4, 0x3

    .line 76
    add-int/2addr v10, v9

    .line 77
    iget-object v11, v1, Landroidx/collection/q0;->b:[I

    .line 79
    aget v11, v11, v10

    .line 81
    iget-object v11, v1, Landroidx/collection/q0;->c:[Ljava/lang/Object;

    .line 83
    aget-object v11, v11, v10

    .line 85
    check-cast v11, Ljava/util/List;

    .line 87
    move-object v12, v11

    .line 88
    check-cast v12, Ljava/util/Collection;

    .line 90
    invoke-interface {v12}, Ljava/util/Collection;->size()I

    .line 93
    move-result v12

    .line 94
    move v13, v0

    .line 95
    :goto_2
    if-ge v13, v12, :cond_0

    .line 97
    invoke-interface {v11, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 100
    move-result-object v14

    .line 101
    check-cast v14, Landroidx/compose/foundation/lazy/layout/t1$b;

    .line 103
    invoke-interface {v14}, Landroidx/compose/foundation/lazy/layout/t1$b;->cancel()V

    .line 106
    add-int/lit8 v13, v13, 0x1

    .line 108
    goto :goto_2

    .line 109
    :cond_0
    invoke-virtual {v1, v10}, Landroidx/collection/a2;->h0(I)Ljava/lang/Object;

    .line 112
    :cond_1
    shr-long/2addr v5, v8

    .line 113
    add-int/lit8 v9, v9, 0x1

    .line 115
    goto :goto_1

    .line 116
    :cond_2
    if-ne v7, v8, :cond_4

    .line 118
    :cond_3
    if-eq v4, v3, :cond_4

    .line 120
    add-int/lit8 v4, v4, 0x1

    .line 122
    goto :goto_0

    .line 123
    :cond_4
    return-void
.end method

.method public final s()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/layout/i;->k:I

    .line 3
    return v0
.end method

.method public final t()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/layout/i;->j:I

    .line 3
    return v0
.end method

.method public final u()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/layout/i;->j:I

    .line 3
    const v1, 0x7fffffff

    .line 6
    if-eq v0, v1, :cond_0

    .line 8
    iget v0, p0, Landroidx/compose/foundation/lazy/layout/i;->k:I

    .line 10
    const/high16 v1, -0x80000000

    .line 12
    if-eq v0, v1, :cond_0

    .line 14
    const/4 v0, 0x1

    .line 15
    return v0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    return v0
.end method
