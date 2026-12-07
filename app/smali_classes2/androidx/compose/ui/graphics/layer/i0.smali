.class public final Landroidx/compose/ui/graphics/layer/i0;
.super Ljava/lang/Object;
.source "LayerSnapshot.android.kt"

# interfaces
.implements Landroidx/compose/ui/graphics/layer/g0;


# annotations
.annotation build Landroidx/annotation/x0;
    value = 0x16
.end annotation

.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLayerSnapshot.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayerSnapshot.android.kt\nandroidx/compose/ui/graphics/layer/LayerSnapshotV22\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,220:1\n54#2:221\n59#2:223\n85#3:222\n90#3:224\n351#4,11:225\n*S KotlinDebug\n*F\n+ 1 LayerSnapshot.android.kt\nandroidx/compose/ui/graphics/layer/LayerSnapshotV22\n*L\n83#1:221\n84#1:223\n83#1:222\n84#1:224\n89#1:225,11\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u00c1\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0096@\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "Landroidx/compose/ui/graphics/layer/i0;",
        "Landroidx/compose/ui/graphics/layer/g0;",
        "<init>",
        "()V",
        "Landroidx/compose/ui/graphics/layer/c;",
        "graphicsLayer",
        "Landroid/graphics/Bitmap;",
        "a",
        "(Landroidx/compose/ui/graphics/layer/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "ui-graphics"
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
        "SMAP\nLayerSnapshot.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayerSnapshot.android.kt\nandroidx/compose/ui/graphics/layer/LayerSnapshotV22\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,220:1\n54#2:221\n59#2:223\n85#3:222\n90#3:224\n351#4,11:225\n*S KotlinDebug\n*F\n+ 1 LayerSnapshot.android.kt\nandroidx/compose/ui/graphics/layer/LayerSnapshotV22\n*L\n83#1:221\n84#1:223\n83#1:222\n84#1:224\n89#1:225,11\n*E\n"
    }
.end annotation


# static fields
.field public static final a:Landroidx/compose/ui/graphics/layer/i0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final b:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/graphics/layer/i0;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/ui/graphics/layer/i0;->a:Landroidx/compose/ui/graphics/layer/i0;

    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public a(Landroidx/compose/ui/graphics/layer/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 9
    .param p1    # Landroidx/compose/ui/graphics/layer/c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/graphics/layer/c;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroid/graphics/Bitmap;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    instance-of v0, p2, Landroidx/compose/ui/graphics/layer/i0$a;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Landroidx/compose/ui/graphics/layer/i0$a;

    .line 8
    iget v1, v0, Landroidx/compose/ui/graphics/layer/i0$a;->h:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/compose/ui/graphics/layer/i0$a;->h:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/compose/ui/graphics/layer/i0$a;

    .line 22
    invoke-direct {v0, p0, p2}, Landroidx/compose/ui/graphics/layer/i0$a;-><init>(Landroidx/compose/ui/graphics/layer/i0;Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p2, v0, Landroidx/compose/ui/graphics/layer/i0$a;->f:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/compose/ui/graphics/layer/i0$a;->h:I

    .line 31
    const/4 v3, 0x1

    .line 32
    const/4 v4, 0x0

    .line 33
    if-eqz v2, :cond_2

    .line 35
    if-ne v2, v3, :cond_1

    .line 37
    iget-object p1, v0, Landroidx/compose/ui/graphics/layer/i0$a;->e:Ljava/lang/Object;

    .line 39
    check-cast p1, Landroidx/compose/ui/graphics/layer/i0$a;

    .line 41
    iget-object p1, v0, Landroidx/compose/ui/graphics/layer/i0$a;->d:Ljava/lang/Object;

    .line 43
    check-cast p1, Landroid/media/ImageReader;

    .line 45
    iget-object p1, v0, Landroidx/compose/ui/graphics/layer/i0$a;->c:Ljava/lang/Object;

    .line 47
    check-cast p1, Ljava/lang/AutoCloseable;

    .line 49
    iget-object v1, v0, Landroidx/compose/ui/graphics/layer/i0$a;->b:Ljava/lang/Object;

    .line 51
    check-cast v1, Landroid/os/Looper;

    .line 53
    iget-object v0, v0, Landroidx/compose/ui/graphics/layer/i0$a;->a:Ljava/lang/Object;

    .line 55
    check-cast v0, Landroidx/compose/ui/graphics/layer/c;

    .line 57
    :try_start_0
    invoke-static {p2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 60
    goto/16 :goto_1

    .line 62
    :catchall_0
    move-exception p2

    .line 63
    goto/16 :goto_2

    .line 65
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 67
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 69
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 72
    throw p1

    .line 73
    :cond_2
    invoke-static {p2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 76
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/layer/c;->F()J

    .line 79
    move-result-wide v5

    .line 80
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 83
    move-result-object p2

    .line 84
    if-nez p2, :cond_3

    .line 86
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 89
    move-result-object p2

    .line 90
    :cond_3
    const/16 v2, 0x20

    .line 92
    shr-long v7, v5, v2

    .line 94
    long-to-int v2, v7

    .line 95
    const-wide v7, 0xffffffffL

    .line 100
    and-long/2addr v5, v7

    .line 101
    long-to-int v5, v5

    .line 102
    invoke-static {v2, v5, v3, v3}, Landroid/media/ImageReader;->newInstance(IIII)Landroid/media/ImageReader;

    .line 105
    move-result-object v2

    .line 106
    :try_start_1
    iput-object p1, v0, Landroidx/compose/ui/graphics/layer/i0$a;->a:Ljava/lang/Object;

    .line 108
    iput-object p2, v0, Landroidx/compose/ui/graphics/layer/i0$a;->b:Ljava/lang/Object;

    .line 110
    iput-object v2, v0, Landroidx/compose/ui/graphics/layer/i0$a;->c:Ljava/lang/Object;

    .line 112
    iput-object v2, v0, Landroidx/compose/ui/graphics/layer/i0$a;->d:Ljava/lang/Object;

    .line 114
    iput-object v0, v0, Landroidx/compose/ui/graphics/layer/i0$a;->e:Ljava/lang/Object;

    .line 116
    iput v3, v0, Landroidx/compose/ui/graphics/layer/i0$a;->h:I

    .line 118
    new-instance v5, Lkotlinx/coroutines/p;

    .line 120
    invoke-static {v0}, Lkotlin/coroutines/intrinsics/IntrinsicsKt;->e(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 123
    move-result-object v0

    .line 124
    invoke-direct {v5, v0, v3}, Lkotlinx/coroutines/p;-><init>(Lkotlin/coroutines/Continuation;I)V

    .line 127
    invoke-virtual {v5}, Lkotlinx/coroutines/p;->j0()V

    .line 130
    new-instance v0, Landroidx/compose/ui/graphics/layer/i0$b;

    .line 132
    invoke-direct {v0, v5}, Landroidx/compose/ui/graphics/layer/i0$b;-><init>(Lkotlinx/coroutines/n;)V

    .line 135
    invoke-static {p2}, Landroidx/core/os/k;->a(Landroid/os/Looper;)Landroid/os/Handler;

    .line 138
    move-result-object p2

    .line 139
    invoke-virtual {v2, v0, p2}, Landroid/media/ImageReader;->setOnImageAvailableListener(Landroid/media/ImageReader$OnImageAvailableListener;Landroid/os/Handler;)V

    .line 142
    invoke-virtual {v2}, Landroid/media/ImageReader;->getSurface()Landroid/view/Surface;

    .line 145
    move-result-object p2

    .line 146
    sget-object v0, Landroidx/compose/ui/graphics/layer/u0;->a:Landroidx/compose/ui/graphics/layer/u0;

    .line 148
    invoke-virtual {v0, p2}, Landroidx/compose/ui/graphics/layer/u0;->b(Landroid/view/Surface;)Landroid/graphics/Canvas;

    .line 151
    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 152
    :try_start_2
    sget-object v3, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 154
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 157
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->a()J

    .line 160
    move-result-wide v6

    .line 161
    invoke-static {v6, v7}, Landroidx/compose/ui/graphics/j2;->t(J)I

    .line 164
    move-result v3

    .line 165
    sget-object v6, Landroid/graphics/PorterDuff$Mode;->CLEAR:Landroid/graphics/PorterDuff$Mode;

    .line 167
    invoke-virtual {v0, v3, v6}, Landroid/graphics/Canvas;->drawColor(ILandroid/graphics/PorterDuff$Mode;)V

    .line 170
    invoke-static {v0}, Landroidx/compose/ui/graphics/h0;->b(Landroid/graphics/Canvas;)Landroidx/compose/ui/graphics/z1;

    .line 173
    move-result-object v3

    .line 174
    invoke-virtual {p1, v3, v4}, Landroidx/compose/ui/graphics/layer/c;->h(Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/layer/c;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 177
    :try_start_3
    invoke-virtual {p2, v0}, Landroid/view/Surface;->unlockCanvasAndPost(Landroid/graphics/Canvas;)V

    .line 180
    invoke-virtual {v5}, Lkotlinx/coroutines/p;->x()Ljava/lang/Object;

    .line 183
    move-result-object p2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 184
    if-ne p2, v1, :cond_4

    .line 186
    return-object v1

    .line 187
    :cond_4
    move-object p1, v2

    .line 188
    :goto_1
    :try_start_4
    check-cast p2, Landroid/media/Image;

    .line 190
    invoke-static {p2}, Landroidx/compose/ui/graphics/layer/l0;->a(Landroid/media/Image;)Landroid/graphics/Bitmap;

    .line 193
    move-result-object p2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 194
    invoke-static {p1, v4}, Lkotlin/jdk7/AutoCloseableKt;->c(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 197
    return-object p2

    .line 198
    :catchall_1
    move-exception p2

    .line 199
    move-object p1, v2

    .line 200
    goto :goto_2

    .line 201
    :catchall_2
    move-exception p1

    .line 202
    :try_start_5
    invoke-virtual {p2, v0}, Landroid/view/Surface;->unlockCanvasAndPost(Landroid/graphics/Canvas;)V

    .line 205
    throw p1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 206
    :goto_2
    :try_start_6
    throw p2
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 207
    :catchall_3
    move-exception v0

    .line 208
    invoke-static {p1, p2}, Lkotlin/jdk7/AutoCloseableKt;->c(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 211
    throw v0
.end method
