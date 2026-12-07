.class public final Landroidx/compose/runtime/snapshots/SnapshotStateSet;
.super Ljava/lang/Object;
.source "SnapshotStateSet.android.kt"

# interfaces
.implements Landroid/os/Parcelable;
.implements Landroidx/compose/runtime/snapshots/c1;
.implements Ljava/util/Set;
.implements Ljava/util/RandomAccess;
.implements Lkotlin/jvm/internal/markers/KMutableSet;


# annotations
.annotation build Landroid/annotation/SuppressLint;
    value = {
        "BanParcelableUsage"
    }
.end annotation

.annotation build Landroidx/compose/runtime/a9;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/runtime/snapshots/SnapshotStateSet$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Landroid/os/Parcelable;",
        "Landroidx/compose/runtime/snapshots/c1;",
        "Ljava/util/Set<",
        "TT;>;",
        "Ljava/util/RandomAccess;",
        "Lkotlin/jvm/internal/markers/KMutableSet;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSnapshotStateSet.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotStateSet.android.kt\nandroidx/compose/runtime/snapshots/SnapshotStateSet\n+ 2 Snapshot.kt\nandroidx/compose/runtime/snapshots/SnapshotKt\n+ 3 SnapshotStateSet.kt\nandroidx/compose/runtime/snapshots/SnapshotStateSetKt\n+ 4 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,142:1\n2529#2:143\n2529#2:153\n2415#2,2:164\n1941#2:166\n2417#2,4:167\n2529#2:187\n2415#2,2:198\n1941#2:200\n2417#2,4:201\n2415#2,2:214\n1941#2:216\n2417#2,2:218\n2420#2:224\n2529#2:236\n2415#2,2:247\n1941#2:249\n2417#2,4:250\n2529#2:270\n2415#2,2:281\n1941#2:283\n2417#2,4:284\n2529#2:296\n139#3,6:144\n145#3:151\n114#3:152\n146#3,9:154\n110#3:163\n155#3,6:172\n139#3,6:178\n145#3:185\n114#3:186\n146#3,9:188\n110#3:197\n155#3,6:206\n164#3:212\n110#3:213\n165#3,4:220\n170#3:226\n139#3,6:227\n145#3:234\n114#3:235\n146#3,9:237\n110#3:246\n155#3,6:255\n139#3,6:261\n145#3:268\n114#3:269\n146#3,9:271\n110#3:280\n155#3,6:289\n114#3:295\n33#4:150\n33#4:184\n33#4:217\n33#4:233\n33#4:267\n1#5:171\n1#5:205\n1#5:225\n1#5:254\n1#5:288\n*S KotlinDebug\n*F\n+ 1 SnapshotStateSet.android.kt\nandroidx/compose/runtime/snapshots/SnapshotStateSet\n*L\n77#1:143\n81#1:153\n81#1:164,2\n81#1:166\n81#1:167,4\n83#1:187\n83#1:198,2\n83#1:200\n83#1:201,4\n87#1:214,2\n87#1:216\n87#1:218,2\n87#1:224\n89#1:236\n89#1:247,2\n89#1:249\n89#1:250,4\n91#1:270\n91#1:281,2\n91#1:283\n91#1:284,4\n105#1:296\n81#1:144,6\n81#1:151\n81#1:152\n81#1:154,9\n81#1:163\n81#1:172,6\n83#1:178,6\n83#1:185\n83#1:186\n83#1:188,9\n83#1:197\n83#1:206,6\n87#1:212\n87#1:213\n87#1:220,4\n87#1:226\n89#1:227,6\n89#1:234\n89#1:235\n89#1:237,9\n89#1:246\n89#1:255,6\n91#1:261,6\n91#1:268\n91#1:269\n91#1:271,9\n91#1:280\n91#1:289,6\n105#1:295\n81#1:150\n83#1:184\n87#1:217\n89#1:233\n91#1:267\n81#1:171\n83#1:205\n87#1:225\n89#1:254\n91#1:288\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\"\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u001e\n\u0002\u0008\u0005\n\u0002\u0010)\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0011\u0008\u0007\u0018\u0000 9*\u0004\u0008\u0000\u0010\u00012\u00020\u00022\u00020\u00032\u0008\u0012\u0004\u0012\u00028\u00000\u00042\u00060\u0005j\u0002`\u0006:\u00019B\u0007\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0017\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0013\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u000e\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0018\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00028\u0000H\u0096\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u001d\u0010\u0017\u001a\u00020\u00122\u000c\u0010\u0016\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0015H\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0012H\u0016\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u0016\u0010\u001c\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u001bH\u0096\u0002\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016\u00a2\u0006\u0004\u0008\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00028\u0000H\u0016\u00a2\u0006\u0004\u0008!\u0010\u0014J\u001d\u0010\"\u001a\u00020\u00122\u000c\u0010\u0016\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0015H\u0016\u00a2\u0006\u0004\u0008\"\u0010\u0018J\u000f\u0010#\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008#\u0010\u0008J\u0017\u0010$\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00028\u0000H\u0016\u00a2\u0006\u0004\u0008$\u0010\u0014J\u001d\u0010%\u001a\u00020\u00122\u000c\u0010\u0016\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0015H\u0016\u00a2\u0006\u0004\u0008%\u0010\u0018J\u001d\u0010&\u001a\u00020\u00122\u000c\u0010\u0016\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0015H\u0016\u00a2\u0006\u0004\u0008&\u0010\u0018J\u001f\u0010+\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020\'2\u0006\u0010*\u001a\u00020)H\u0016\u00a2\u0006\u0004\u0008+\u0010,J\u000f\u0010-\u001a\u00020)H\u0016\u00a2\u0006\u0004\u0008-\u0010.R$\u00103\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t8\u0016@RX\u0096\u000e\u00a2\u0006\u000c\n\u0004\u0008/\u00100\u001a\u0004\u00081\u00102R \u00106\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u000e8AX\u0080\u0004\u00a2\u0006\u000c\u0012\u0004\u00085\u0010\u0008\u001a\u0004\u00084\u0010\u0010R\u0014\u00108\u001a\u00020)8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u00087\u0010.\u00a8\u0006:"
    }
    d2 = {
        "Landroidx/compose/runtime/snapshots/SnapshotStateSet;",
        "T",
        "Landroid/os/Parcelable;",
        "Landroidx/compose/runtime/snapshots/c1;",
        "",
        "Ljava/util/RandomAccess;",
        "Lkotlin/collections/RandomAccess;",
        "<init>",
        "()V",
        "Landroidx/compose/runtime/snapshots/e1;",
        "value",
        "",
        "c",
        "(Landroidx/compose/runtime/snapshots/e1;)V",
        "",
        "m",
        "()Ljava/util/Set;",
        "element",
        "",
        "contains",
        "(Ljava/lang/Object;)Z",
        "",
        "elements",
        "containsAll",
        "(Ljava/util/Collection;)Z",
        "isEmpty",
        "()Z",
        "",
        "iterator",
        "()Ljava/util/Iterator;",
        "",
        "toString",
        "()Ljava/lang/String;",
        "add",
        "addAll",
        "clear",
        "remove",
        "removeAll",
        "retainAll",
        "Landroid/os/Parcel;",
        "parcel",
        "",
        "flags",
        "writeToParcel",
        "(Landroid/os/Parcel;I)V",
        "describeContents",
        "()I",
        "a",
        "Landroidx/compose/runtime/snapshots/e1;",
        "M",
        "()Landroidx/compose/runtime/snapshots/e1;",
        "firstStateRecord",
        "e",
        "i",
        "debuggerDisplayValue",
        "j",
        "size",
        "b",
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
        "SMAP\nSnapshotStateSet.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotStateSet.android.kt\nandroidx/compose/runtime/snapshots/SnapshotStateSet\n+ 2 Snapshot.kt\nandroidx/compose/runtime/snapshots/SnapshotKt\n+ 3 SnapshotStateSet.kt\nandroidx/compose/runtime/snapshots/SnapshotStateSetKt\n+ 4 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,142:1\n2529#2:143\n2529#2:153\n2415#2,2:164\n1941#2:166\n2417#2,4:167\n2529#2:187\n2415#2,2:198\n1941#2:200\n2417#2,4:201\n2415#2,2:214\n1941#2:216\n2417#2,2:218\n2420#2:224\n2529#2:236\n2415#2,2:247\n1941#2:249\n2417#2,4:250\n2529#2:270\n2415#2,2:281\n1941#2:283\n2417#2,4:284\n2529#2:296\n139#3,6:144\n145#3:151\n114#3:152\n146#3,9:154\n110#3:163\n155#3,6:172\n139#3,6:178\n145#3:185\n114#3:186\n146#3,9:188\n110#3:197\n155#3,6:206\n164#3:212\n110#3:213\n165#3,4:220\n170#3:226\n139#3,6:227\n145#3:234\n114#3:235\n146#3,9:237\n110#3:246\n155#3,6:255\n139#3,6:261\n145#3:268\n114#3:269\n146#3,9:271\n110#3:280\n155#3,6:289\n114#3:295\n33#4:150\n33#4:184\n33#4:217\n33#4:233\n33#4:267\n1#5:171\n1#5:205\n1#5:225\n1#5:254\n1#5:288\n*S KotlinDebug\n*F\n+ 1 SnapshotStateSet.android.kt\nandroidx/compose/runtime/snapshots/SnapshotStateSet\n*L\n77#1:143\n81#1:153\n81#1:164,2\n81#1:166\n81#1:167,4\n83#1:187\n83#1:198,2\n83#1:200\n83#1:201,4\n87#1:214,2\n87#1:216\n87#1:218,2\n87#1:224\n89#1:236\n89#1:247,2\n89#1:249\n89#1:250,4\n91#1:270\n91#1:281,2\n91#1:283\n91#1:284,4\n105#1:296\n81#1:144,6\n81#1:151\n81#1:152\n81#1:154,9\n81#1:163\n81#1:172,6\n83#1:178,6\n83#1:185\n83#1:186\n83#1:188,9\n83#1:197\n83#1:206,6\n87#1:212\n87#1:213\n87#1:220,4\n87#1:226\n89#1:227,6\n89#1:234\n89#1:235\n89#1:237,9\n89#1:246\n89#1:255,6\n91#1:261,6\n91#1:268\n91#1:269\n91#1:271,9\n91#1:280\n91#1:289,6\n105#1:295\n81#1:150\n83#1:184\n87#1:217\n89#1:233\n91#1:267\n81#1:171\n83#1:205\n87#1:225\n89#1:254\n91#1:288\n*E\n"
    }
.end annotation


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Landroidx/compose/runtime/snapshots/SnapshotStateSet<",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation

    .annotation build Lkotlin/jvm/JvmField;
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final b:Landroidx/compose/runtime/snapshots/SnapshotStateSet$b;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final c:I


# instance fields
.field private a:Landroidx/compose/runtime/snapshots/e1;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/runtime/snapshots/SnapshotStateSet$b;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/runtime/snapshots/SnapshotStateSet;->b:Landroidx/compose/runtime/snapshots/SnapshotStateSet$b;

    .line 8
    new-instance v0, Landroidx/compose/runtime/snapshots/SnapshotStateSet$a;

    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 13
    sput-object v0, Landroidx/compose/runtime/snapshots/SnapshotStateSet;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 15
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    invoke-static {}, Landroidx/compose/runtime/external/kotlinx/collections/immutable/a;->K()Landroidx/compose/runtime/external/kotlinx/collections/immutable/i;

    .line 7
    move-result-object v0

    .line 8
    invoke-static {p0, v0}, Landroidx/compose/runtime/snapshots/s0;->j(Landroidx/compose/runtime/snapshots/SnapshotStateSet;Landroidx/compose/runtime/external/kotlinx/collections/immutable/i;)Landroidx/compose/runtime/snapshots/e1;

    .line 11
    move-result-object v0

    .line 12
    iput-object v0, p0, Landroidx/compose/runtime/snapshots/SnapshotStateSet;->a:Landroidx/compose/runtime/snapshots/e1;

    .line 14
    return-void
.end method

.method public static synthetic b(Ljava/util/Collection;Ljava/util/Set;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/runtime/snapshots/SnapshotStateSet;->l(Ljava/util/Collection;Ljava/util/Set;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic i()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private static final l(Ljava/util/Collection;Ljava/util/Set;)Z
    .locals 0

    .prologue
    .line 1
    check-cast p0, Ljava/lang/Iterable;

    .line 3
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->f6(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/util/Collection;

    .line 9
    invoke-interface {p1, p0}, Ljava/util/Set;->retainAll(Ljava/util/Collection;)Z

    .line 12
    move-result p0

    .line 13
    return p0
.end method


# virtual methods
.method public M()Landroidx/compose/runtime/snapshots/e1;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/snapshots/SnapshotStateSet;->a:Landroidx/compose/runtime/snapshots/e1;

    .line 3
    return-object v0
.end method

.method public add(Ljava/lang/Object;)Z
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)Z"
        }
    .end annotation

    .prologue
    .line 1
    :cond_0
    invoke-static {}, Landroidx/compose/runtime/snapshots/s0;->a()Ljava/lang/Object;

    .line 4
    move-result-object v0

    .line 5
    monitor-enter v0

    .line 6
    :try_start_0
    iget-object v1, p0, Landroidx/compose/runtime/snapshots/SnapshotStateSet;->a:Landroidx/compose/runtime/snapshots/e1;

    .line 8
    const-string v2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateSetStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateSetKt.withCurrent>"

    .line 10
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    check-cast v1, Landroidx/compose/runtime/snapshots/g1;

    .line 15
    invoke-static {v1}, Landroidx/compose/runtime/snapshots/a0;->J(Landroidx/compose/runtime/snapshots/e1;)Landroidx/compose/runtime/snapshots/e1;

    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Landroidx/compose/runtime/snapshots/g1;

    .line 21
    invoke-virtual {v1}, Landroidx/compose/runtime/snapshots/g1;->k()I

    .line 24
    move-result v2

    .line 25
    invoke-virtual {v1}, Landroidx/compose/runtime/snapshots/g1;->l()Landroidx/compose/runtime/external/kotlinx/collections/immutable/i;

    .line 28
    move-result-object v1

    .line 29
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 31
    monitor-exit v0

    .line 32
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 35
    invoke-interface {v1, p1}, Landroidx/compose/runtime/external/kotlinx/collections/immutable/i;->add(Ljava/lang/Object;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/i;

    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 42
    move-result v1

    .line 43
    if-eqz v1, :cond_1

    .line 45
    const/4 p1, 0x0

    .line 46
    return p1

    .line 47
    :cond_1
    iget-object v1, p0, Landroidx/compose/runtime/snapshots/SnapshotStateSet;->a:Landroidx/compose/runtime/snapshots/e1;

    .line 49
    const-string v3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateSetStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateSetKt.writable>"

    .line 51
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 54
    check-cast v1, Landroidx/compose/runtime/snapshots/g1;

    .line 56
    invoke-static {}, Landroidx/compose/runtime/snapshots/a0;->O()Ljava/lang/Object;

    .line 59
    move-result-object v3

    .line 60
    monitor-enter v3

    .line 61
    :try_start_1
    sget-object v4, Landroidx/compose/runtime/snapshots/m;->e:Landroidx/compose/runtime/snapshots/m$a;

    .line 63
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 66
    invoke-static {}, Landroidx/compose/runtime/snapshots/a0;->L()Landroidx/compose/runtime/snapshots/m;

    .line 69
    move-result-object v4

    .line 70
    invoke-static {v1, p0, v4}, Landroidx/compose/runtime/snapshots/a0;->y0(Landroidx/compose/runtime/snapshots/e1;Landroidx/compose/runtime/snapshots/c1;Landroidx/compose/runtime/snapshots/m;)Landroidx/compose/runtime/snapshots/e1;

    .line 73
    move-result-object v1

    .line 74
    check-cast v1, Landroidx/compose/runtime/snapshots/g1;

    .line 76
    invoke-static {v1, v2, v0}, Landroidx/compose/runtime/snapshots/s0;->b(Landroidx/compose/runtime/snapshots/g1;ILandroidx/compose/runtime/external/kotlinx/collections/immutable/i;)Z

    .line 79
    move-result v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 80
    monitor-exit v3

    .line 81
    invoke-static {v4, p0}, Landroidx/compose/runtime/snapshots/a0;->a0(Landroidx/compose/runtime/snapshots/m;Landroidx/compose/runtime/snapshots/c1;)V

    .line 84
    if-eqz v0, :cond_0

    .line 86
    const/4 p1, 0x1

    .line 87
    return p1

    .line 88
    :catchall_0
    move-exception p1

    .line 89
    monitor-exit v3

    .line 90
    throw p1

    .line 91
    :catchall_1
    move-exception p1

    .line 92
    monitor-exit v0

    .line 93
    throw p1
.end method

.method public addAll(Ljava/util/Collection;)Z
    .locals 5
    .param p1    # Ljava/util/Collection;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "+TT;>;)Z"
        }
    .end annotation

    .prologue
    .line 1
    :cond_0
    invoke-static {}, Landroidx/compose/runtime/snapshots/s0;->a()Ljava/lang/Object;

    .line 4
    move-result-object v0

    .line 5
    monitor-enter v0

    .line 6
    :try_start_0
    iget-object v1, p0, Landroidx/compose/runtime/snapshots/SnapshotStateSet;->a:Landroidx/compose/runtime/snapshots/e1;

    .line 8
    const-string v2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateSetStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateSetKt.withCurrent>"

    .line 10
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    check-cast v1, Landroidx/compose/runtime/snapshots/g1;

    .line 15
    invoke-static {v1}, Landroidx/compose/runtime/snapshots/a0;->J(Landroidx/compose/runtime/snapshots/e1;)Landroidx/compose/runtime/snapshots/e1;

    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Landroidx/compose/runtime/snapshots/g1;

    .line 21
    invoke-virtual {v1}, Landroidx/compose/runtime/snapshots/g1;->k()I

    .line 24
    move-result v2

    .line 25
    invoke-virtual {v1}, Landroidx/compose/runtime/snapshots/g1;->l()Landroidx/compose/runtime/external/kotlinx/collections/immutable/i;

    .line 28
    move-result-object v1

    .line 29
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 31
    monitor-exit v0

    .line 32
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 35
    invoke-interface {v1, p1}, Landroidx/compose/runtime/external/kotlinx/collections/immutable/i;->addAll(Ljava/util/Collection;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/i;

    .line 38
    move-result-object v0

    .line 39
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 42
    move-result v1

    .line 43
    if-eqz v1, :cond_1

    .line 45
    const/4 p1, 0x0

    .line 46
    return p1

    .line 47
    :cond_1
    iget-object v1, p0, Landroidx/compose/runtime/snapshots/SnapshotStateSet;->a:Landroidx/compose/runtime/snapshots/e1;

    .line 49
    const-string v3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateSetStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateSetKt.writable>"

    .line 51
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 54
    check-cast v1, Landroidx/compose/runtime/snapshots/g1;

    .line 56
    invoke-static {}, Landroidx/compose/runtime/snapshots/a0;->O()Ljava/lang/Object;

    .line 59
    move-result-object v3

    .line 60
    monitor-enter v3

    .line 61
    :try_start_1
    sget-object v4, Landroidx/compose/runtime/snapshots/m;->e:Landroidx/compose/runtime/snapshots/m$a;

    .line 63
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 66
    invoke-static {}, Landroidx/compose/runtime/snapshots/a0;->L()Landroidx/compose/runtime/snapshots/m;

    .line 69
    move-result-object v4

    .line 70
    invoke-static {v1, p0, v4}, Landroidx/compose/runtime/snapshots/a0;->y0(Landroidx/compose/runtime/snapshots/e1;Landroidx/compose/runtime/snapshots/c1;Landroidx/compose/runtime/snapshots/m;)Landroidx/compose/runtime/snapshots/e1;

    .line 73
    move-result-object v1

    .line 74
    check-cast v1, Landroidx/compose/runtime/snapshots/g1;

    .line 76
    invoke-static {v1, v2, v0}, Landroidx/compose/runtime/snapshots/s0;->b(Landroidx/compose/runtime/snapshots/g1;ILandroidx/compose/runtime/external/kotlinx/collections/immutable/i;)Z

    .line 79
    move-result v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 80
    monitor-exit v3

    .line 81
    invoke-static {v4, p0}, Landroidx/compose/runtime/snapshots/a0;->a0(Landroidx/compose/runtime/snapshots/m;Landroidx/compose/runtime/snapshots/c1;)V

    .line 84
    if-eqz v0, :cond_0

    .line 86
    const/4 p1, 0x1

    .line 87
    return p1

    .line 88
    :catchall_0
    move-exception p1

    .line 89
    monitor-exit v3

    .line 90
    throw p1

    .line 91
    :catchall_1
    move-exception p1

    .line 92
    monitor-exit v0

    .line 93
    throw p1
.end method

.method public c(Landroidx/compose/runtime/snapshots/e1;)V
    .locals 1
    .param p1    # Landroidx/compose/runtime/snapshots/e1;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/snapshots/SnapshotStateSet;->a:Landroidx/compose/runtime/snapshots/e1;

    .line 3
    invoke-virtual {p1, v0}, Landroidx/compose/runtime/snapshots/e1;->i(Landroidx/compose/runtime/snapshots/e1;)V

    .line 6
    check-cast p1, Landroidx/compose/runtime/snapshots/g1;

    .line 8
    iput-object p1, p0, Landroidx/compose/runtime/snapshots/SnapshotStateSet;->a:Landroidx/compose/runtime/snapshots/e1;

    .line 10
    return-void
.end method

.method public clear()V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/snapshots/SnapshotStateSet;->a:Landroidx/compose/runtime/snapshots/e1;

    .line 3
    const-string v1, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateSetStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateSetKt.writable>"

    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    check-cast v0, Landroidx/compose/runtime/snapshots/g1;

    .line 10
    invoke-static {}, Landroidx/compose/runtime/snapshots/a0;->O()Ljava/lang/Object;

    .line 13
    move-result-object v1

    .line 14
    monitor-enter v1

    .line 15
    :try_start_0
    sget-object v2, Landroidx/compose/runtime/snapshots/m;->e:Landroidx/compose/runtime/snapshots/m$a;

    .line 17
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    invoke-static {}, Landroidx/compose/runtime/snapshots/a0;->L()Landroidx/compose/runtime/snapshots/m;

    .line 23
    move-result-object v2

    .line 24
    invoke-static {v0, p0, v2}, Landroidx/compose/runtime/snapshots/a0;->y0(Landroidx/compose/runtime/snapshots/e1;Landroidx/compose/runtime/snapshots/c1;Landroidx/compose/runtime/snapshots/m;)Landroidx/compose/runtime/snapshots/e1;

    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Landroidx/compose/runtime/snapshots/g1;

    .line 30
    invoke-static {}, Landroidx/compose/runtime/snapshots/s0;->a()Ljava/lang/Object;

    .line 33
    move-result-object v3

    .line 34
    monitor-enter v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 35
    :try_start_1
    invoke-static {}, Landroidx/compose/runtime/external/kotlinx/collections/immutable/a;->K()Landroidx/compose/runtime/external/kotlinx/collections/immutable/i;

    .line 38
    move-result-object v4

    .line 39
    invoke-virtual {v0, v4}, Landroidx/compose/runtime/snapshots/g1;->n(Landroidx/compose/runtime/external/kotlinx/collections/immutable/i;)V

    .line 42
    invoke-virtual {v0}, Landroidx/compose/runtime/snapshots/g1;->k()I

    .line 45
    move-result v4

    .line 46
    add-int/lit8 v4, v4, 0x1

    .line 48
    invoke-virtual {v0, v4}, Landroidx/compose/runtime/snapshots/g1;->m(I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 51
    :try_start_2
    monitor-exit v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 52
    monitor-exit v1

    .line 53
    invoke-static {v2, p0}, Landroidx/compose/runtime/snapshots/a0;->a0(Landroidx/compose/runtime/snapshots/m;Landroidx/compose/runtime/snapshots/c1;)V

    .line 56
    return-void

    .line 57
    :catchall_0
    move-exception v0

    .line 58
    goto :goto_0

    .line 59
    :catchall_1
    move-exception v0

    .line 60
    :try_start_3
    monitor-exit v3

    .line 61
    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 62
    :goto_0
    monitor-exit v1

    .line 63
    throw v0
.end method

.method public contains(Ljava/lang/Object;)Z
    .locals 1

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/runtime/snapshots/s0;->f(Landroidx/compose/runtime/snapshots/SnapshotStateSet;)Landroidx/compose/runtime/snapshots/g1;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/runtime/snapshots/g1;->l()Landroidx/compose/runtime/external/kotlinx/collections/immutable/i;

    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public containsAll(Ljava/util/Collection;)Z
    .locals 1
    .param p1    # Ljava/util/Collection;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "*>;)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/runtime/snapshots/s0;->f(Landroidx/compose/runtime/snapshots/SnapshotStateSet;)Landroidx/compose/runtime/snapshots/g1;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/runtime/snapshots/g1;->l()Landroidx/compose/runtime/external/kotlinx/collections/immutable/i;

    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0, p1}, Ljava/util/Set;->containsAll(Ljava/util/Collection;)Z

    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public describeContents()I
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final e()Ljava/util/Set;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "getDebuggerDisplayValue"
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/snapshots/SnapshotStateSet;->a:Landroidx/compose/runtime/snapshots/e1;

    .line 3
    const-string v1, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateSetStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateSetKt.withCurrent>"

    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    check-cast v0, Landroidx/compose/runtime/snapshots/g1;

    .line 10
    invoke-static {v0}, Landroidx/compose/runtime/snapshots/a0;->J(Landroidx/compose/runtime/snapshots/e1;)Landroidx/compose/runtime/snapshots/e1;

    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Landroidx/compose/runtime/snapshots/g1;

    .line 16
    invoke-virtual {v0}, Landroidx/compose/runtime/snapshots/g1;->l()Landroidx/compose/runtime/external/kotlinx/collections/immutable/i;

    .line 19
    move-result-object v0

    .line 20
    return-object v0
.end method

.method public isEmpty()Z
    .locals 1

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/runtime/snapshots/s0;->f(Landroidx/compose/runtime/snapshots/SnapshotStateSet;)Landroidx/compose/runtime/snapshots/g1;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/runtime/snapshots/g1;->l()Landroidx/compose/runtime/external/kotlinx/collections/immutable/i;

    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Ljava/util/Set;->isEmpty()Z

    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public iterator()Ljava/util/Iterator;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/runtime/snapshots/f1;

    .line 3
    invoke-static {p0}, Landroidx/compose/runtime/snapshots/s0;->f(Landroidx/compose/runtime/snapshots/SnapshotStateSet;)Landroidx/compose/runtime/snapshots/g1;

    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Landroidx/compose/runtime/snapshots/g1;->l()Landroidx/compose/runtime/external/kotlinx/collections/immutable/i;

    .line 10
    move-result-object v1

    .line 11
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 14
    move-result-object v1

    .line 15
    invoke-direct {v0, p0, v1}, Landroidx/compose/runtime/snapshots/f1;-><init>(Landroidx/compose/runtime/snapshots/SnapshotStateSet;Ljava/util/Iterator;)V

    .line 18
    return-object v0
.end method

.method public j()I
    .locals 1

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/runtime/snapshots/s0;->f(Landroidx/compose/runtime/snapshots/SnapshotStateSet;)Landroidx/compose/runtime/snapshots/g1;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/runtime/snapshots/g1;->l()Landroidx/compose/runtime/external/kotlinx/collections/immutable/i;

    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Ljava/util/Set;->size()I

    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public final m()Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/runtime/snapshots/s0;->f(Landroidx/compose/runtime/snapshots/SnapshotStateSet;)Landroidx/compose/runtime/snapshots/g1;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/runtime/snapshots/g1;->l()Landroidx/compose/runtime/external/kotlinx/collections/immutable/i;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public remove(Ljava/lang/Object;)Z
    .locals 5

    .prologue
    .line 1
    :cond_0
    invoke-static {}, Landroidx/compose/runtime/snapshots/s0;->a()Ljava/lang/Object;

    .line 4
    move-result-object v0

    .line 5
    monitor-enter v0

    .line 6
    :try_start_0
    iget-object v1, p0, Landroidx/compose/runtime/snapshots/SnapshotStateSet;->a:Landroidx/compose/runtime/snapshots/e1;

    .line 8
    const-string v2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateSetStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateSetKt.withCurrent>"

    .line 10
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    check-cast v1, Landroidx/compose/runtime/snapshots/g1;

    .line 15
    invoke-static {v1}, Landroidx/compose/runtime/snapshots/a0;->J(Landroidx/compose/runtime/snapshots/e1;)Landroidx/compose/runtime/snapshots/e1;

    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Landroidx/compose/runtime/snapshots/g1;

    .line 21
    invoke-virtual {v1}, Landroidx/compose/runtime/snapshots/g1;->k()I

    .line 24
    move-result v2

    .line 25
    invoke-virtual {v1}, Landroidx/compose/runtime/snapshots/g1;->l()Landroidx/compose/runtime/external/kotlinx/collections/immutable/i;

    .line 28
    move-result-object v1

    .line 29
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 31
    monitor-exit v0

    .line 32
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 35
    invoke-interface {v1, p1}, Landroidx/compose/runtime/external/kotlinx/collections/immutable/i;->remove(Ljava/lang/Object;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/i;

    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 42
    move-result v1

    .line 43
    if-eqz v1, :cond_1

    .line 45
    const/4 p1, 0x0

    .line 46
    return p1

    .line 47
    :cond_1
    iget-object v1, p0, Landroidx/compose/runtime/snapshots/SnapshotStateSet;->a:Landroidx/compose/runtime/snapshots/e1;

    .line 49
    const-string v3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateSetStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateSetKt.writable>"

    .line 51
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 54
    check-cast v1, Landroidx/compose/runtime/snapshots/g1;

    .line 56
    invoke-static {}, Landroidx/compose/runtime/snapshots/a0;->O()Ljava/lang/Object;

    .line 59
    move-result-object v3

    .line 60
    monitor-enter v3

    .line 61
    :try_start_1
    sget-object v4, Landroidx/compose/runtime/snapshots/m;->e:Landroidx/compose/runtime/snapshots/m$a;

    .line 63
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 66
    invoke-static {}, Landroidx/compose/runtime/snapshots/a0;->L()Landroidx/compose/runtime/snapshots/m;

    .line 69
    move-result-object v4

    .line 70
    invoke-static {v1, p0, v4}, Landroidx/compose/runtime/snapshots/a0;->y0(Landroidx/compose/runtime/snapshots/e1;Landroidx/compose/runtime/snapshots/c1;Landroidx/compose/runtime/snapshots/m;)Landroidx/compose/runtime/snapshots/e1;

    .line 73
    move-result-object v1

    .line 74
    check-cast v1, Landroidx/compose/runtime/snapshots/g1;

    .line 76
    invoke-static {v1, v2, v0}, Landroidx/compose/runtime/snapshots/s0;->b(Landroidx/compose/runtime/snapshots/g1;ILandroidx/compose/runtime/external/kotlinx/collections/immutable/i;)Z

    .line 79
    move-result v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 80
    monitor-exit v3

    .line 81
    invoke-static {v4, p0}, Landroidx/compose/runtime/snapshots/a0;->a0(Landroidx/compose/runtime/snapshots/m;Landroidx/compose/runtime/snapshots/c1;)V

    .line 84
    if-eqz v0, :cond_0

    .line 86
    const/4 p1, 0x1

    .line 87
    return p1

    .line 88
    :catchall_0
    move-exception p1

    .line 89
    monitor-exit v3

    .line 90
    throw p1

    .line 91
    :catchall_1
    move-exception p1

    .line 92
    monitor-exit v0

    .line 93
    throw p1
.end method

.method public removeAll(Ljava/util/Collection;)Z
    .locals 5
    .param p1    # Ljava/util/Collection;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "*>;)Z"
        }
    .end annotation

    .prologue
    .line 1
    :cond_0
    invoke-static {}, Landroidx/compose/runtime/snapshots/s0;->a()Ljava/lang/Object;

    .line 4
    move-result-object v0

    .line 5
    monitor-enter v0

    .line 6
    :try_start_0
    iget-object v1, p0, Landroidx/compose/runtime/snapshots/SnapshotStateSet;->a:Landroidx/compose/runtime/snapshots/e1;

    .line 8
    const-string v2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateSetStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateSetKt.withCurrent>"

    .line 10
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    check-cast v1, Landroidx/compose/runtime/snapshots/g1;

    .line 15
    invoke-static {v1}, Landroidx/compose/runtime/snapshots/a0;->J(Landroidx/compose/runtime/snapshots/e1;)Landroidx/compose/runtime/snapshots/e1;

    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Landroidx/compose/runtime/snapshots/g1;

    .line 21
    invoke-virtual {v1}, Landroidx/compose/runtime/snapshots/g1;->k()I

    .line 24
    move-result v2

    .line 25
    invoke-virtual {v1}, Landroidx/compose/runtime/snapshots/g1;->l()Landroidx/compose/runtime/external/kotlinx/collections/immutable/i;

    .line 28
    move-result-object v1

    .line 29
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 31
    monitor-exit v0

    .line 32
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 35
    invoke-interface {v1, p1}, Landroidx/compose/runtime/external/kotlinx/collections/immutable/i;->removeAll(Ljava/util/Collection;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/i;

    .line 38
    move-result-object v0

    .line 39
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 42
    move-result v1

    .line 43
    if-eqz v1, :cond_1

    .line 45
    const/4 p1, 0x0

    .line 46
    return p1

    .line 47
    :cond_1
    iget-object v1, p0, Landroidx/compose/runtime/snapshots/SnapshotStateSet;->a:Landroidx/compose/runtime/snapshots/e1;

    .line 49
    const-string v3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateSetStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateSetKt.writable>"

    .line 51
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 54
    check-cast v1, Landroidx/compose/runtime/snapshots/g1;

    .line 56
    invoke-static {}, Landroidx/compose/runtime/snapshots/a0;->O()Ljava/lang/Object;

    .line 59
    move-result-object v3

    .line 60
    monitor-enter v3

    .line 61
    :try_start_1
    sget-object v4, Landroidx/compose/runtime/snapshots/m;->e:Landroidx/compose/runtime/snapshots/m$a;

    .line 63
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 66
    invoke-static {}, Landroidx/compose/runtime/snapshots/a0;->L()Landroidx/compose/runtime/snapshots/m;

    .line 69
    move-result-object v4

    .line 70
    invoke-static {v1, p0, v4}, Landroidx/compose/runtime/snapshots/a0;->y0(Landroidx/compose/runtime/snapshots/e1;Landroidx/compose/runtime/snapshots/c1;Landroidx/compose/runtime/snapshots/m;)Landroidx/compose/runtime/snapshots/e1;

    .line 73
    move-result-object v1

    .line 74
    check-cast v1, Landroidx/compose/runtime/snapshots/g1;

    .line 76
    invoke-static {v1, v2, v0}, Landroidx/compose/runtime/snapshots/s0;->b(Landroidx/compose/runtime/snapshots/g1;ILandroidx/compose/runtime/external/kotlinx/collections/immutable/i;)Z

    .line 79
    move-result v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 80
    monitor-exit v3

    .line 81
    invoke-static {v4, p0}, Landroidx/compose/runtime/snapshots/a0;->a0(Landroidx/compose/runtime/snapshots/m;Landroidx/compose/runtime/snapshots/c1;)V

    .line 84
    if-eqz v0, :cond_0

    .line 86
    const/4 p1, 0x1

    .line 87
    return p1

    .line 88
    :catchall_0
    move-exception p1

    .line 89
    monitor-exit v3

    .line 90
    throw p1

    .line 91
    :catchall_1
    move-exception p1

    .line 92
    monitor-exit v0

    .line 93
    throw p1
.end method

.method public retainAll(Ljava/util/Collection;)Z
    .locals 1
    .param p1    # Ljava/util/Collection;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "*>;)Z"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/runtime/snapshots/r0;

    .line 3
    invoke-direct {v0, p1}, Landroidx/compose/runtime/snapshots/r0;-><init>(Ljava/util/Collection;)V

    .line 6
    invoke-static {p0, v0}, Landroidx/compose/runtime/snapshots/s0;->i(Landroidx/compose/runtime/snapshots/SnapshotStateSet;Lkotlin/jvm/functions/Function1;)Z

    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public final bridge size()I
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/runtime/snapshots/SnapshotStateSet;->j()I

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public toArray()[Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-static {p0}, Lkotlin/jvm/internal/CollectionToArray;->a(Ljava/util/Collection;)[Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public toArray([Ljava/lang/Object;)[Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([TT;)[TT;"
        }
    .end annotation

    .prologue
    .line 2
    invoke-static {p0, p1}, Lkotlin/jvm/internal/CollectionToArray;->b(Ljava/util/Collection;[Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public toString()Ljava/lang/String;
    .locals 3
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/snapshots/SnapshotStateSet;->a:Landroidx/compose/runtime/snapshots/e1;

    .line 3
    const-string v1, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateSetStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateSet>"

    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    check-cast v0, Landroidx/compose/runtime/snapshots/g1;

    .line 10
    invoke-static {v0}, Landroidx/compose/runtime/snapshots/a0;->J(Landroidx/compose/runtime/snapshots/e1;)Landroidx/compose/runtime/snapshots/e1;

    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Landroidx/compose/runtime/snapshots/g1;

    .line 16
    new-instance v1, Ljava/lang/StringBuilder;

    .line 18
    const-string v2, "SnapshotStateSet(value="

    .line 20
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 23
    invoke-virtual {v0}, Landroidx/compose/runtime/snapshots/g1;->l()Landroidx/compose/runtime/external/kotlinx/collections/immutable/i;

    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 30
    const-string v0, ")@"

    .line 32
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 38
    move-result v0

    .line 39
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 42
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    move-result-object v0

    .line 46
    return-object v0
.end method

.method public writeToParcel(Landroid/os/Parcel;I)V
    .locals 1
    .param p1    # Landroid/os/Parcel;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/runtime/snapshots/SnapshotStateSet;->m()Ljava/util/Set;

    .line 4
    move-result-object p2

    .line 5
    invoke-virtual {p0}, Landroidx/compose/runtime/snapshots/SnapshotStateSet;->j()I

    .line 8
    move-result v0

    .line 9
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 12
    invoke-interface {p2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 15
    move-result-object p2

    .line 16
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 22
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    move-result-object p2

    .line 26
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeValue(Ljava/lang/Object;)V

    .line 29
    :cond_0
    return-void
.end method
