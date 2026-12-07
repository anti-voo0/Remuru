.class public final Landroidx/compose/runtime/snapshots/s0;
.super Ljava/lang/Object;
.source "SnapshotStateSet.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSnapshotStateSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotStateSet.kt\nandroidx/compose/runtime/snapshots/SnapshotStateSetKt\n+ 2 Snapshot.kt\nandroidx/compose/runtime/snapshots/SnapshotKt\n+ 3 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,255:1\n114#1:256\n120#1,5:268\n125#1:274\n114#1:275\n126#1,7:277\n110#1:284\n134#1:293\n114#1:295\n110#1:297\n114#1:308\n110#1:310\n110#1:320\n2529#2:257\n2415#2,2:258\n1941#2:260\n2417#2,4:262\n2529#2:267\n2529#2:276\n2415#2,2:285\n1941#2:287\n2417#2,4:288\n2529#2:296\n2415#2,2:298\n1941#2:300\n2417#2,4:302\n2529#2:309\n2415#2,2:311\n1941#2:313\n2417#2,4:315\n2415#2,2:321\n1941#2:323\n2417#2,2:325\n2420#2:328\n33#3:261\n33#3:273\n33#3:294\n33#3:301\n33#3:307\n33#3:314\n33#3:324\n33#3:327\n33#3:330\n26#3,4:331\n1#4:266\n1#4:292\n1#4:306\n1#4:319\n1#4:329\n*S KotlinDebug\n*F\n+ 1 SnapshotStateSet.kt\nandroidx/compose/runtime/snapshots/SnapshotStateSetKt\n*L\n103#1:256\n117#1:268,5\n117#1:274\n117#1:275\n117#1:277,7\n117#1:284\n117#1:293\n125#1:295\n132#1:297\n145#1:308\n154#1:310\n164#1:320\n103#1:257\n110#1:258,2\n110#1:260\n110#1:262,4\n114#1:267\n117#1:276\n117#1:285,2\n117#1:287\n117#1:288,4\n125#1:296\n132#1:298,2\n132#1:300\n132#1:302,4\n145#1:309\n154#1:311,2\n154#1:313\n154#1:315,4\n164#1:321,2\n164#1:323\n164#1:325,2\n164#1:328\n110#1:261\n117#1:273\n124#1:294\n132#1:301\n144#1:307\n154#1:314\n164#1:324\n165#1:327\n177#1:330\n206#1:331,4\n110#1:266\n117#1:292\n132#1:306\n154#1:319\n164#1:329\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000N\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010#\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000b\u001aE\u0010\u0007\u001a\u00028\u0000\"\u0004\u0008\u0000\u0010\u0000\"\u0004\u0008\u0001\u0010\u0001*\u0008\u0012\u0004\u0012\u00028\u00010\u00022\u001d\u0010\u0006\u001a\u0019\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00010\u0004\u0012\u0004\u0012\u00028\u00000\u0003\u00a2\u0006\u0002\u0008\u0005H\u0080\u0008\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u001aE\u0010\t\u001a\u00028\u0000\"\u0004\u0008\u0000\u0010\u0000\"\u0004\u0008\u0001\u0010\u0001*\u0008\u0012\u0004\u0012\u00028\u00010\u00022\u001d\u0010\u0006\u001a\u0019\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00010\u0004\u0012\u0004\u0012\u00028\u00000\u0003\u00a2\u0006\u0002\u0008\u0005H\u0080\u0008\u00a2\u0006\u0004\u0008\t\u0010\u0008\u001a9\u0010\u000c\u001a\u00020\u000b\"\u0004\u0008\u0000\u0010\u0001*\u0008\u0012\u0004\u0012\u00028\u00000\u00022\u0018\u0010\u0006\u001a\u0014\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\n\u0012\u0004\u0012\u00020\u000b0\u0003H\u0000\u00a2\u0006\u0004\u0008\u000c\u0010\r\u001a@\u0010\u000e\u001a\u00028\u0000\"\u0004\u0008\u0000\u0010\u0000\"\u0004\u0008\u0001\u0010\u0001*\u0008\u0012\u0004\u0012\u00028\u00010\u00022\u0018\u0010\u0006\u001a\u0014\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00010\n\u0012\u0004\u0012\u00028\u00000\u0003H\u0080\u0008\u00a2\u0006\u0004\u0008\u000e\u0010\u0008\u001a@\u0010\u0010\u001a\u00020\u000b\"\u0004\u0008\u0000\u0010\u0001*\u0008\u0012\u0004\u0012\u00028\u00000\u00022\u001e\u0010\u0006\u001a\u001a\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\u000f\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\u000f0\u0003H\u0080\u0008\u00a2\u0006\u0004\u0008\u0010\u0010\r\u001a \u0010\u0012\u001a\u00020\u0011\"\u0004\u0008\u0000\u0010\u0001*\u0008\u0012\u0004\u0012\u00028\u00000\u0002H\u0080\u0008\u00a2\u0006\u0004\u0008\u0012\u0010\u0013\u001a5\u0010\u0017\u001a\u00020\u000b\"\u0004\u0008\u0000\u0010\u0001*\u0008\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u0015\u001a\u00020\u00142\u000c\u0010\u0016\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u000fH\u0000\u00a2\u0006\u0004\u0008\u0017\u0010\u0018\u001a-\u0010\u001b\u001a\u00020\u001a\"\u0004\u0008\u0000\u0010\u0001*\u0008\u0012\u0004\u0012\u00028\u00000\u00022\u000c\u0010\u0019\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u000fH\u0000\u00a2\u0006\u0004\u0008\u001b\u0010\u001c\"\u0018\u0010!\u001a\u00060\u001dj\u0002`\u001e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001f\u0010 \"$\u0010$\u001a\u00020\u0014\"\u0004\u0008\u0000\u0010\u0001*\u0008\u0012\u0004\u0012\u00028\u00000\u00028@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\"\u0010#\"0\u0010(\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\u0008\u0000\u0010\u0001*\u0008\u0012\u0004\u0012\u00028\u00000\u00028@X\u0080\u0004\u00a2\u0006\u000c\u0012\u0004\u0008\'\u0010\u0013\u001a\u0004\u0008%\u0010&\u00a8\u0006)"
    }
    d2 = {
        "R",
        "T",
        "Landroidx/compose/runtime/snapshots/SnapshotStateSet;",
        "Lkotlin/Function1;",
        "Landroidx/compose/runtime/snapshots/g1;",
        "Lkotlin/ExtensionFunctionType;",
        "block",
        "l",
        "(Landroidx/compose/runtime/snapshots/SnapshotStateSet;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;",
        "k",
        "",
        "",
        "i",
        "(Landroidx/compose/runtime/snapshots/SnapshotStateSet;Lkotlin/jvm/functions/Function1;)Z",
        "h",
        "Landroidx/compose/runtime/external/kotlinx/collections/immutable/i;",
        "d",
        "",
        "c",
        "(Landroidx/compose/runtime/snapshots/SnapshotStateSet;)V",
        "",
        "currentModification",
        "newSet",
        "b",
        "(Landroidx/compose/runtime/snapshots/g1;ILandroidx/compose/runtime/external/kotlinx/collections/immutable/i;)Z",
        "set",
        "Landroidx/compose/runtime/snapshots/e1;",
        "j",
        "(Landroidx/compose/runtime/snapshots/SnapshotStateSet;Landroidx/compose/runtime/external/kotlinx/collections/immutable/i;)Landroidx/compose/runtime/snapshots/e1;",
        "",
        "Landroidx/compose/runtime/platform/SynchronizedObject;",
        "a",
        "Ljava/lang/Object;",
        "sync",
        "e",
        "(Landroidx/compose/runtime/snapshots/SnapshotStateSet;)I",
        "modification",
        "f",
        "(Landroidx/compose/runtime/snapshots/SnapshotStateSet;)Landroidx/compose/runtime/snapshots/g1;",
        "g",
        "readable",
        "runtime"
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
        "SMAP\nSnapshotStateSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotStateSet.kt\nandroidx/compose/runtime/snapshots/SnapshotStateSetKt\n+ 2 Snapshot.kt\nandroidx/compose/runtime/snapshots/SnapshotKt\n+ 3 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,255:1\n114#1:256\n120#1,5:268\n125#1:274\n114#1:275\n126#1,7:277\n110#1:284\n134#1:293\n114#1:295\n110#1:297\n114#1:308\n110#1:310\n110#1:320\n2529#2:257\n2415#2,2:258\n1941#2:260\n2417#2,4:262\n2529#2:267\n2529#2:276\n2415#2,2:285\n1941#2:287\n2417#2,4:288\n2529#2:296\n2415#2,2:298\n1941#2:300\n2417#2,4:302\n2529#2:309\n2415#2,2:311\n1941#2:313\n2417#2,4:315\n2415#2,2:321\n1941#2:323\n2417#2,2:325\n2420#2:328\n33#3:261\n33#3:273\n33#3:294\n33#3:301\n33#3:307\n33#3:314\n33#3:324\n33#3:327\n33#3:330\n26#3,4:331\n1#4:266\n1#4:292\n1#4:306\n1#4:319\n1#4:329\n*S KotlinDebug\n*F\n+ 1 SnapshotStateSet.kt\nandroidx/compose/runtime/snapshots/SnapshotStateSetKt\n*L\n103#1:256\n117#1:268,5\n117#1:274\n117#1:275\n117#1:277,7\n117#1:284\n117#1:293\n125#1:295\n132#1:297\n145#1:308\n154#1:310\n164#1:320\n103#1:257\n110#1:258,2\n110#1:260\n110#1:262,4\n114#1:267\n117#1:276\n117#1:285,2\n117#1:287\n117#1:288,4\n125#1:296\n132#1:298,2\n132#1:300\n132#1:302,4\n145#1:309\n154#1:311,2\n154#1:313\n154#1:315,4\n164#1:321,2\n164#1:323\n164#1:325,2\n164#1:328\n110#1:261\n117#1:273\n124#1:294\n132#1:301\n144#1:307\n154#1:314\n164#1:324\n165#1:327\n177#1:330\n206#1:331,4\n110#1:266\n117#1:292\n132#1:306\n154#1:319\n164#1:329\n*E\n"
    }
.end annotation


# static fields
.field private static final a:Ljava/lang/Object;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Ljava/lang/Object;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/runtime/snapshots/s0;->a:Ljava/lang/Object;

    .line 8
    return-void
.end method

.method public static final synthetic a()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/runtime/snapshots/s0;->a:Ljava/lang/Object;

    .line 3
    return-object v0
.end method

.method public static final b(Landroidx/compose/runtime/snapshots/g1;ILandroidx/compose/runtime/external/kotlinx/collections/immutable/i;)Z
    .locals 2
    .param p0    # Landroidx/compose/runtime/snapshots/g1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/external/kotlinx/collections/immutable/i;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/compose/runtime/snapshots/g1<",
            "TT;>;I",
            "Landroidx/compose/runtime/external/kotlinx/collections/immutable/i<",
            "+TT;>;)Z"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/runtime/snapshots/s0;->a:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-virtual {p0}, Landroidx/compose/runtime/snapshots/g1;->k()I

    .line 7
    move-result v1

    .line 8
    if-ne v1, p1, :cond_0

    .line 10
    invoke-virtual {p0, p2}, Landroidx/compose/runtime/snapshots/g1;->n(Landroidx/compose/runtime/external/kotlinx/collections/immutable/i;)V

    .line 13
    invoke-virtual {p0}, Landroidx/compose/runtime/snapshots/g1;->k()I

    .line 16
    move-result p1

    .line 17
    const/4 p2, 0x1

    .line 18
    add-int/2addr p1, p2

    .line 19
    invoke-virtual {p0, p1}, Landroidx/compose/runtime/snapshots/g1;->m(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    goto :goto_0

    .line 23
    :catchall_0
    move-exception p0

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    const/4 p2, 0x0

    .line 26
    :goto_0
    monitor-exit v0

    .line 27
    return p2

    .line 28
    :goto_1
    monitor-exit v0

    .line 29
    throw p0
.end method

.method public static final c(Landroidx/compose/runtime/snapshots/SnapshotStateSet;)V
    .locals 5
    .param p0    # Landroidx/compose/runtime/snapshots/SnapshotStateSet;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/compose/runtime/snapshots/SnapshotStateSet<",
            "TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/runtime/snapshots/SnapshotStateSet;->M()Landroidx/compose/runtime/snapshots/e1;

    .line 4
    move-result-object v0

    .line 5
    const-string v1, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateSetStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateSetKt.writable>"

    .line 7
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    check-cast v0, Landroidx/compose/runtime/snapshots/g1;

    .line 12
    invoke-static {}, Landroidx/compose/runtime/snapshots/a0;->O()Ljava/lang/Object;

    .line 15
    move-result-object v1

    .line 16
    monitor-enter v1

    .line 17
    :try_start_0
    sget-object v2, Landroidx/compose/runtime/snapshots/m;->e:Landroidx/compose/runtime/snapshots/m$a;

    .line 19
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    invoke-static {}, Landroidx/compose/runtime/snapshots/a0;->L()Landroidx/compose/runtime/snapshots/m;

    .line 25
    move-result-object v2

    .line 26
    invoke-static {v0, p0, v2}, Landroidx/compose/runtime/snapshots/a0;->y0(Landroidx/compose/runtime/snapshots/e1;Landroidx/compose/runtime/snapshots/c1;Landroidx/compose/runtime/snapshots/m;)Landroidx/compose/runtime/snapshots/e1;

    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Landroidx/compose/runtime/snapshots/g1;

    .line 32
    sget-object v3, Landroidx/compose/runtime/snapshots/s0;->a:Ljava/lang/Object;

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
    move-exception p0

    .line 58
    goto :goto_0

    .line 59
    :catchall_1
    move-exception p0

    .line 60
    :try_start_3
    monitor-exit v3

    .line 61
    throw p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 62
    :goto_0
    monitor-exit v1

    .line 63
    throw p0
.end method

.method public static final d(Landroidx/compose/runtime/snapshots/SnapshotStateSet;Lkotlin/jvm/functions/Function1;)Z
    .locals 5
    .param p0    # Landroidx/compose/runtime/snapshots/SnapshotStateSet;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/compose/runtime/snapshots/SnapshotStateSet<",
            "TT;>;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/runtime/external/kotlinx/collections/immutable/i<",
            "+TT;>;+",
            "Landroidx/compose/runtime/external/kotlinx/collections/immutable/i<",
            "+TT;>;>;)Z"
        }
    .end annotation

    .prologue
    .line 1
    :cond_0
    sget-object v0, Landroidx/compose/runtime/snapshots/s0;->a:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-virtual {p0}, Landroidx/compose/runtime/snapshots/SnapshotStateSet;->M()Landroidx/compose/runtime/snapshots/e1;

    .line 7
    move-result-object v1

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
    invoke-interface {p1, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    move-result-object v0

    .line 39
    check-cast v0, Landroidx/compose/runtime/external/kotlinx/collections/immutable/i;

    .line 41
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 44
    move-result v1

    .line 45
    if-eqz v1, :cond_1

    .line 47
    const/4 p0, 0x0

    .line 48
    return p0

    .line 49
    :cond_1
    invoke-virtual {p0}, Landroidx/compose/runtime/snapshots/SnapshotStateSet;->M()Landroidx/compose/runtime/snapshots/e1;

    .line 52
    move-result-object v1

    .line 53
    const-string v3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateSetStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateSetKt.writable>"

    .line 55
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 58
    check-cast v1, Landroidx/compose/runtime/snapshots/g1;

    .line 60
    invoke-static {}, Landroidx/compose/runtime/snapshots/a0;->O()Ljava/lang/Object;

    .line 63
    move-result-object v3

    .line 64
    monitor-enter v3

    .line 65
    :try_start_1
    sget-object v4, Landroidx/compose/runtime/snapshots/m;->e:Landroidx/compose/runtime/snapshots/m$a;

    .line 67
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 70
    invoke-static {}, Landroidx/compose/runtime/snapshots/a0;->L()Landroidx/compose/runtime/snapshots/m;

    .line 73
    move-result-object v4

    .line 74
    invoke-static {v1, p0, v4}, Landroidx/compose/runtime/snapshots/a0;->y0(Landroidx/compose/runtime/snapshots/e1;Landroidx/compose/runtime/snapshots/c1;Landroidx/compose/runtime/snapshots/m;)Landroidx/compose/runtime/snapshots/e1;

    .line 77
    move-result-object v1

    .line 78
    check-cast v1, Landroidx/compose/runtime/snapshots/g1;

    .line 80
    invoke-static {v1, v2, v0}, Landroidx/compose/runtime/snapshots/s0;->b(Landroidx/compose/runtime/snapshots/g1;ILandroidx/compose/runtime/external/kotlinx/collections/immutable/i;)Z

    .line 83
    move-result v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 84
    monitor-exit v3

    .line 85
    invoke-static {v4, p0}, Landroidx/compose/runtime/snapshots/a0;->a0(Landroidx/compose/runtime/snapshots/m;Landroidx/compose/runtime/snapshots/c1;)V

    .line 88
    if-eqz v0, :cond_0

    .line 90
    const/4 p0, 0x1

    .line 91
    return p0

    .line 92
    :catchall_0
    move-exception p0

    .line 93
    monitor-exit v3

    .line 94
    throw p0

    .line 95
    :catchall_1
    move-exception p0

    .line 96
    monitor-exit v0

    .line 97
    throw p0
.end method

.method public static final e(Landroidx/compose/runtime/snapshots/SnapshotStateSet;)I
    .locals 1
    .param p0    # Landroidx/compose/runtime/snapshots/SnapshotStateSet;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/compose/runtime/snapshots/SnapshotStateSet<",
            "TT;>;)I"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/runtime/snapshots/SnapshotStateSet;->M()Landroidx/compose/runtime/snapshots/e1;

    .line 4
    move-result-object p0

    .line 5
    const-string v0, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateSetStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateSetKt.withCurrent>"

    .line 7
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    check-cast p0, Landroidx/compose/runtime/snapshots/g1;

    .line 12
    invoke-static {p0}, Landroidx/compose/runtime/snapshots/a0;->J(Landroidx/compose/runtime/snapshots/e1;)Landroidx/compose/runtime/snapshots/e1;

    .line 15
    move-result-object p0

    .line 16
    check-cast p0, Landroidx/compose/runtime/snapshots/g1;

    .line 18
    invoke-virtual {p0}, Landroidx/compose/runtime/snapshots/g1;->k()I

    .line 21
    move-result p0

    .line 22
    return p0
.end method

.method public static final f(Landroidx/compose/runtime/snapshots/SnapshotStateSet;)Landroidx/compose/runtime/snapshots/g1;
    .locals 2
    .param p0    # Landroidx/compose/runtime/snapshots/SnapshotStateSet;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/compose/runtime/snapshots/SnapshotStateSet<",
            "TT;>;)",
            "Landroidx/compose/runtime/snapshots/g1<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/runtime/snapshots/SnapshotStateSet;->M()Landroidx/compose/runtime/snapshots/e1;

    .line 4
    move-result-object v0

    .line 5
    const-string v1, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateSetStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateSetKt.<get-readable>>"

    .line 7
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    check-cast v0, Landroidx/compose/runtime/snapshots/g1;

    .line 12
    invoke-static {v0, p0}, Landroidx/compose/runtime/snapshots/a0;->i0(Landroidx/compose/runtime/snapshots/e1;Landroidx/compose/runtime/snapshots/c1;)Landroidx/compose/runtime/snapshots/e1;

    .line 15
    move-result-object p0

    .line 16
    check-cast p0, Landroidx/compose/runtime/snapshots/g1;

    .line 18
    return-object p0
.end method

.method public static synthetic g(Landroidx/compose/runtime/snapshots/SnapshotStateSet;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public static final h(Landroidx/compose/runtime/snapshots/SnapshotStateSet;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;
    .locals 6
    .param p0    # Landroidx/compose/runtime/snapshots/SnapshotStateSet;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            "T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/compose/runtime/snapshots/SnapshotStateSet<",
            "TT;>;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/util/Set<",
            "TT;>;+TR;>;)TR;"
        }
    .end annotation

    .prologue
    .line 1
    :cond_0
    sget-object v0, Landroidx/compose/runtime/snapshots/s0;->a:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-virtual {p0}, Landroidx/compose/runtime/snapshots/SnapshotStateSet;->M()Landroidx/compose/runtime/snapshots/e1;

    .line 7
    move-result-object v1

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
    if-eqz v1, :cond_2

    .line 34
    invoke-interface {v1}, Landroidx/compose/runtime/external/kotlinx/collections/immutable/i;->builder()Landroidx/compose/runtime/external/kotlinx/collections/immutable/i$a;

    .line 37
    move-result-object v0

    .line 38
    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    move-result-object v3

    .line 42
    invoke-interface {v0}, Landroidx/compose/runtime/external/kotlinx/collections/immutable/i$a;->build()Landroidx/compose/runtime/external/kotlinx/collections/immutable/i;

    .line 45
    move-result-object v0

    .line 46
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 49
    move-result v1

    .line 50
    if-nez v1, :cond_1

    .line 52
    invoke-virtual {p0}, Landroidx/compose/runtime/snapshots/SnapshotStateSet;->M()Landroidx/compose/runtime/snapshots/e1;

    .line 55
    move-result-object v1

    .line 56
    const-string v4, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateSetStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateSetKt.writable>"

    .line 58
    invoke-static {v1, v4}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 61
    check-cast v1, Landroidx/compose/runtime/snapshots/g1;

    .line 63
    invoke-static {}, Landroidx/compose/runtime/snapshots/a0;->O()Ljava/lang/Object;

    .line 66
    move-result-object v4

    .line 67
    monitor-enter v4

    .line 68
    :try_start_1
    sget-object v5, Landroidx/compose/runtime/snapshots/m;->e:Landroidx/compose/runtime/snapshots/m$a;

    .line 70
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 73
    invoke-static {}, Landroidx/compose/runtime/snapshots/a0;->L()Landroidx/compose/runtime/snapshots/m;

    .line 76
    move-result-object v5

    .line 77
    invoke-static {v1, p0, v5}, Landroidx/compose/runtime/snapshots/a0;->y0(Landroidx/compose/runtime/snapshots/e1;Landroidx/compose/runtime/snapshots/c1;Landroidx/compose/runtime/snapshots/m;)Landroidx/compose/runtime/snapshots/e1;

    .line 80
    move-result-object v1

    .line 81
    check-cast v1, Landroidx/compose/runtime/snapshots/g1;

    .line 83
    invoke-static {v1, v2, v0}, Landroidx/compose/runtime/snapshots/s0;->b(Landroidx/compose/runtime/snapshots/g1;ILandroidx/compose/runtime/external/kotlinx/collections/immutable/i;)Z

    .line 86
    move-result v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 87
    monitor-exit v4

    .line 88
    invoke-static {v5, p0}, Landroidx/compose/runtime/snapshots/a0;->a0(Landroidx/compose/runtime/snapshots/m;Landroidx/compose/runtime/snapshots/c1;)V

    .line 91
    if-eqz v0, :cond_0

    .line 93
    goto :goto_0

    .line 94
    :catchall_0
    move-exception p0

    .line 95
    monitor-exit v4

    .line 96
    throw p0

    .line 97
    :cond_1
    :goto_0
    return-object v3

    .line 98
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 100
    const-string p1, "No set to mutate"

    .line 102
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 105
    throw p0

    .line 106
    :catchall_1
    move-exception p0

    .line 107
    monitor-exit v0

    .line 108
    throw p0
.end method

.method public static final i(Landroidx/compose/runtime/snapshots/SnapshotStateSet;Lkotlin/jvm/functions/Function1;)Z
    .locals 6
    .param p0    # Landroidx/compose/runtime/snapshots/SnapshotStateSet;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/compose/runtime/snapshots/SnapshotStateSet<",
            "TT;>;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/util/Set<",
            "TT;>;",
            "Ljava/lang/Boolean;",
            ">;)Z"
        }
    .end annotation

    .prologue
    .line 1
    :cond_0
    sget-object v0, Landroidx/compose/runtime/snapshots/s0;->a:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-virtual {p0}, Landroidx/compose/runtime/snapshots/SnapshotStateSet;->M()Landroidx/compose/runtime/snapshots/e1;

    .line 7
    move-result-object v1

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
    if-eqz v1, :cond_2

    .line 34
    invoke-interface {v1}, Landroidx/compose/runtime/external/kotlinx/collections/immutable/i;->builder()Landroidx/compose/runtime/external/kotlinx/collections/immutable/i$a;

    .line 37
    move-result-object v0

    .line 38
    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    move-result-object v3

    .line 42
    invoke-interface {v0}, Landroidx/compose/runtime/external/kotlinx/collections/immutable/i$a;->build()Landroidx/compose/runtime/external/kotlinx/collections/immutable/i;

    .line 45
    move-result-object v0

    .line 46
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 49
    move-result v1

    .line 50
    if-nez v1, :cond_1

    .line 52
    invoke-virtual {p0}, Landroidx/compose/runtime/snapshots/SnapshotStateSet;->M()Landroidx/compose/runtime/snapshots/e1;

    .line 55
    move-result-object v1

    .line 56
    const-string v4, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateSetStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateSetKt.writable>"

    .line 58
    invoke-static {v1, v4}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 61
    check-cast v1, Landroidx/compose/runtime/snapshots/g1;

    .line 63
    invoke-static {}, Landroidx/compose/runtime/snapshots/a0;->O()Ljava/lang/Object;

    .line 66
    move-result-object v4

    .line 67
    monitor-enter v4

    .line 68
    :try_start_1
    sget-object v5, Landroidx/compose/runtime/snapshots/m;->e:Landroidx/compose/runtime/snapshots/m$a;

    .line 70
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 73
    invoke-static {}, Landroidx/compose/runtime/snapshots/a0;->L()Landroidx/compose/runtime/snapshots/m;

    .line 76
    move-result-object v5

    .line 77
    invoke-static {v1, p0, v5}, Landroidx/compose/runtime/snapshots/a0;->y0(Landroidx/compose/runtime/snapshots/e1;Landroidx/compose/runtime/snapshots/c1;Landroidx/compose/runtime/snapshots/m;)Landroidx/compose/runtime/snapshots/e1;

    .line 80
    move-result-object v1

    .line 81
    check-cast v1, Landroidx/compose/runtime/snapshots/g1;

    .line 83
    invoke-static {v1, v2, v0}, Landroidx/compose/runtime/snapshots/s0;->b(Landroidx/compose/runtime/snapshots/g1;ILandroidx/compose/runtime/external/kotlinx/collections/immutable/i;)Z

    .line 86
    move-result v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 87
    monitor-exit v4

    .line 88
    invoke-static {v5, p0}, Landroidx/compose/runtime/snapshots/a0;->a0(Landroidx/compose/runtime/snapshots/m;Landroidx/compose/runtime/snapshots/c1;)V

    .line 91
    if-eqz v0, :cond_0

    .line 93
    goto :goto_0

    .line 94
    :catchall_0
    move-exception p0

    .line 95
    monitor-exit v4

    .line 96
    throw p0

    .line 97
    :cond_1
    :goto_0
    check-cast v3, Ljava/lang/Boolean;

    .line 99
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 102
    move-result p0

    .line 103
    return p0

    .line 104
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 106
    const-string p1, "No set to mutate"

    .line 108
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 111
    throw p0

    .line 112
    :catchall_1
    move-exception p0

    .line 113
    monitor-exit v0

    .line 114
    throw p0
.end method

.method public static final j(Landroidx/compose/runtime/snapshots/SnapshotStateSet;Landroidx/compose/runtime/external/kotlinx/collections/immutable/i;)Landroidx/compose/runtime/snapshots/e1;
    .locals 3
    .param p0    # Landroidx/compose/runtime/snapshots/SnapshotStateSet;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/runtime/external/kotlinx/collections/immutable/i;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/compose/runtime/snapshots/SnapshotStateSet<",
            "TT;>;",
            "Landroidx/compose/runtime/external/kotlinx/collections/immutable/i<",
            "+TT;>;)",
            "Landroidx/compose/runtime/snapshots/e1;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance p0, Landroidx/compose/runtime/snapshots/g1;

    .line 3
    invoke-static {}, Landroidx/compose/runtime/snapshots/a0;->L()Landroidx/compose/runtime/snapshots/m;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/runtime/snapshots/m;->p()J

    .line 10
    move-result-wide v0

    .line 11
    invoke-direct {p0, v0, v1, p1}, Landroidx/compose/runtime/snapshots/g1;-><init>(JLandroidx/compose/runtime/external/kotlinx/collections/immutable/i;)V

    .line 14
    sget-object v0, Landroidx/compose/runtime/snapshots/m;->e:Landroidx/compose/runtime/snapshots/m$a;

    .line 16
    invoke-virtual {v0}, Landroidx/compose/runtime/snapshots/m$a;->l()Z

    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 22
    new-instance v0, Landroidx/compose/runtime/snapshots/g1;

    .line 24
    const/4 v1, 0x1

    .line 25
    int-to-long v1, v1

    .line 26
    invoke-direct {v0, v1, v2, p1}, Landroidx/compose/runtime/snapshots/g1;-><init>(JLandroidx/compose/runtime/external/kotlinx/collections/immutable/i;)V

    .line 29
    invoke-virtual {p0, v0}, Landroidx/compose/runtime/snapshots/e1;->i(Landroidx/compose/runtime/snapshots/e1;)V

    .line 32
    :cond_0
    return-object p0
.end method

.method public static final k(Landroidx/compose/runtime/snapshots/SnapshotStateSet;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;
    .locals 1
    .param p0    # Landroidx/compose/runtime/snapshots/SnapshotStateSet;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            "T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/compose/runtime/snapshots/SnapshotStateSet<",
            "TT;>;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/runtime/snapshots/g1<",
            "TT;>;+TR;>;)TR;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/runtime/snapshots/SnapshotStateSet;->M()Landroidx/compose/runtime/snapshots/e1;

    .line 4
    move-result-object p0

    .line 5
    const-string v0, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateSetStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateSetKt.withCurrent>"

    .line 7
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    check-cast p0, Landroidx/compose/runtime/snapshots/g1;

    .line 12
    invoke-static {p0}, Landroidx/compose/runtime/snapshots/a0;->J(Landroidx/compose/runtime/snapshots/e1;)Landroidx/compose/runtime/snapshots/e1;

    .line 15
    move-result-object p0

    .line 16
    invoke-interface {p1, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method

.method public static final l(Landroidx/compose/runtime/snapshots/SnapshotStateSet;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;
    .locals 3
    .param p0    # Landroidx/compose/runtime/snapshots/SnapshotStateSet;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            "T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/compose/runtime/snapshots/SnapshotStateSet<",
            "TT;>;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/runtime/snapshots/g1<",
            "TT;>;+TR;>;)TR;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/runtime/snapshots/SnapshotStateSet;->M()Landroidx/compose/runtime/snapshots/e1;

    .line 4
    move-result-object v0

    .line 5
    const-string v1, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateSetStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateSetKt.writable>"

    .line 7
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    check-cast v0, Landroidx/compose/runtime/snapshots/g1;

    .line 12
    invoke-static {}, Landroidx/compose/runtime/snapshots/a0;->O()Ljava/lang/Object;

    .line 15
    move-result-object v1

    .line 16
    monitor-enter v1

    .line 17
    :try_start_0
    sget-object v2, Landroidx/compose/runtime/snapshots/m;->e:Landroidx/compose/runtime/snapshots/m$a;

    .line 19
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    invoke-static {}, Landroidx/compose/runtime/snapshots/a0;->L()Landroidx/compose/runtime/snapshots/m;

    .line 25
    move-result-object v2

    .line 26
    invoke-static {v0, p0, v2}, Landroidx/compose/runtime/snapshots/a0;->y0(Landroidx/compose/runtime/snapshots/e1;Landroidx/compose/runtime/snapshots/c1;Landroidx/compose/runtime/snapshots/m;)Landroidx/compose/runtime/snapshots/e1;

    .line 29
    move-result-object v0

    .line 30
    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    monitor-exit v1

    .line 35
    invoke-static {v2, p0}, Landroidx/compose/runtime/snapshots/a0;->a0(Landroidx/compose/runtime/snapshots/m;Landroidx/compose/runtime/snapshots/c1;)V

    .line 38
    return-object p1

    .line 39
    :catchall_0
    move-exception p0

    .line 40
    monitor-exit v1

    .line 41
    throw p0
.end method
