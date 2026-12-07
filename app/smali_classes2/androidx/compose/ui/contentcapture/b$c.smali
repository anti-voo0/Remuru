.class final Landroidx/compose/ui/contentcapture/b$c;
.super Ljava/lang/Object;
.source "AndroidContentCaptureManager.android.kt"


# annotations
.annotation build Landroidx/annotation/x0;
    value = 0x1f
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/ui/contentcapture/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAndroidContentCaptureManager.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidContentCaptureManager.android.kt\nandroidx/compose/ui/contentcapture/AndroidContentCaptureManager$ViewTranslationHelperMethods\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,684:1\n13500#2,2:685\n*S KotlinDebug\n*F\n+ 1 AndroidContentCaptureManager.android.kt\nandroidx/compose/ui/contentcapture/AndroidContentCaptureManager$ViewTranslationHelperMethods\n*L\n578#1:685,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u00c3\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\u0008\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0002\u00a2\u0006\u0004\u0008\n\u0010\u000bJ7\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000f\u001a\u00020\u000e2\u000e\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0010H\u0007\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\'\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\u0008\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0007\u00a2\u0006\u0004\u0008\u0015\u0010\u000b\u00a8\u0006\u0016"
    }
    d2 = {
        "Landroidx/compose/ui/contentcapture/b$c;",
        "",
        "<init>",
        "()V",
        "Landroidx/compose/ui/contentcapture/b;",
        "contentCaptureManager",
        "Landroid/util/LongSparseArray;",
        "Landroid/view/translation/ViewTranslationResponse;",
        "response",
        "",
        "b",
        "(Landroidx/compose/ui/contentcapture/b;Landroid/util/LongSparseArray;)V",
        "",
        "virtualIds",
        "",
        "supportedFormats",
        "Ljava/util/function/Consumer;",
        "Landroid/view/translation/ViewTranslationRequest;",
        "requestsCollector",
        "c",
        "(Landroidx/compose/ui/contentcapture/b;[J[ILjava/util/function/Consumer;)V",
        "d",
        "ui"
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
        "SMAP\nAndroidContentCaptureManager.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidContentCaptureManager.android.kt\nandroidx/compose/ui/contentcapture/AndroidContentCaptureManager$ViewTranslationHelperMethods\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,684:1\n13500#2,2:685\n*S KotlinDebug\n*F\n+ 1 AndroidContentCaptureManager.android.kt\nandroidx/compose/ui/contentcapture/AndroidContentCaptureManager$ViewTranslationHelperMethods\n*L\n578#1:685,2\n*E\n"
    }
.end annotation


# static fields
.field public static final a:Landroidx/compose/ui/contentcapture/b$c;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/contentcapture/b$c;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/ui/contentcapture/b$c;->a:Landroidx/compose/ui/contentcapture/b$c;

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

.method public static synthetic a(Landroidx/compose/ui/contentcapture/b;Landroid/util/LongSparseArray;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/ui/contentcapture/b$c;->e(Landroidx/compose/ui/contentcapture/b;Landroid/util/LongSparseArray;)V

    .line 4
    return-void
.end method

.method private final b(Landroidx/compose/ui/contentcapture/b;Landroid/util/LongSparseArray;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/contentcapture/b;",
            "Landroid/util/LongSparseArray<",
            "Landroid/view/translation/ViewTranslationResponse;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p2}, Landroid/util/LongSparseArray;->size()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    if-ge v1, v0, :cond_1

    .line 8
    invoke-virtual {p2, v1}, Landroid/util/LongSparseArray;->keyAt(I)J

    .line 11
    move-result-wide v2

    .line 12
    invoke-virtual {p2, v2, v3}, Landroid/util/LongSparseArray;->get(J)Ljava/lang/Object;

    .line 15
    move-result-object v4

    .line 16
    invoke-static {v4}, Landroidx/compose/ui/contentcapture/c;->a(Ljava/lang/Object;)Landroid/view/translation/ViewTranslationResponse;

    .line 19
    move-result-object v4

    .line 20
    if-eqz v4, :cond_0

    .line 22
    const-string v5, "android:text"

    .line 24
    invoke-static {v4, v5}, Landroidx/compose/ui/contentcapture/d;->a(Landroid/view/translation/ViewTranslationResponse;Ljava/lang/String;)Landroid/view/translation/TranslationResponseValue;

    .line 27
    move-result-object v4

    .line 28
    if-eqz v4, :cond_0

    .line 30
    invoke-static {v4}, Landroidx/compose/ui/contentcapture/e;->a(Landroid/view/translation/TranslationResponseValue;)Ljava/lang/CharSequence;

    .line 33
    move-result-object v4

    .line 34
    if-eqz v4, :cond_0

    .line 36
    invoke-virtual {p1}, Landroidx/compose/ui/contentcapture/b;->o()Landroidx/collection/q0;

    .line 39
    move-result-object v5

    .line 40
    long-to-int v2, v2

    .line 41
    invoke-virtual {v5, v2}, Landroidx/collection/q0;->n(I)Ljava/lang/Object;

    .line 44
    move-result-object v2

    .line 45
    check-cast v2, Landroidx/compose/ui/semantics/b0;

    .line 47
    if-eqz v2, :cond_0

    .line 49
    invoke-virtual {v2}, Landroidx/compose/ui/semantics/b0;->b()Landroidx/compose/ui/semantics/z;

    .line 52
    move-result-object v2

    .line 53
    if-eqz v2, :cond_0

    .line 55
    invoke-virtual {v2}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 58
    move-result-object v2

    .line 59
    sget-object v3, Landroidx/compose/ui/semantics/r;->a:Landroidx/compose/ui/semantics/r;

    .line 61
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/r;->E()Landroidx/compose/ui/semantics/j0;

    .line 64
    move-result-object v3

    .line 65
    invoke-static {v2, v3}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 68
    move-result-object v2

    .line 69
    check-cast v2, Landroidx/compose/ui/semantics/a;

    .line 71
    if-eqz v2, :cond_0

    .line 73
    invoke-virtual {v2}, Landroidx/compose/ui/semantics/a;->a()Lkotlin/Function;

    .line 76
    move-result-object v2

    .line 77
    check-cast v2, Lkotlin/jvm/functions/Function1;

    .line 79
    if-eqz v2, :cond_0

    .line 81
    new-instance v3, Landroidx/compose/ui/text/f;

    .line 83
    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 86
    move-result-object v4

    .line 87
    const/4 v5, 0x2

    .line 88
    const/4 v6, 0x0

    .line 89
    invoke-direct {v3, v4, v6, v5, v6}, Landroidx/compose/ui/text/f;-><init>(Ljava/lang/String;Ljava/util/List;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 92
    invoke-interface {v2, v3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 95
    move-result-object v2

    .line 96
    check-cast v2, Ljava/lang/Boolean;

    .line 98
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 100
    goto :goto_0

    .line 101
    :cond_1
    return-void
.end method

.method private static final e(Landroidx/compose/ui/contentcapture/b;Landroid/util/LongSparseArray;)V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/contentcapture/b$c;->a:Landroidx/compose/ui/contentcapture/b$c;

    .line 3
    invoke-direct {v0, p0, p1}, Landroidx/compose/ui/contentcapture/b$c;->b(Landroidx/compose/ui/contentcapture/b;Landroid/util/LongSparseArray;)V

    .line 6
    return-void
.end method


# virtual methods
.method public final c(Landroidx/compose/ui/contentcapture/b;[J[ILjava/util/function/Consumer;)V
    .locals 14
    .param p1    # Landroidx/compose/ui/contentcapture/b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # [J
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # [I
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Ljava/util/function/Consumer;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/x0;
        value = 0x1f
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/contentcapture/b;",
            "[J[I",
            "Ljava/util/function/Consumer<",
            "Landroid/view/translation/ViewTranslationRequest;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p2

    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    :goto_0
    if-ge v2, v1, :cond_2

    .line 7
    aget-wide v3, v0, v2

    .line 9
    invoke-virtual {p1}, Landroidx/compose/ui/contentcapture/b;->o()Landroidx/collection/q0;

    .line 12
    move-result-object v5

    .line 13
    long-to-int v3, v3

    .line 14
    invoke-virtual {v5, v3}, Landroidx/collection/q0;->n(I)Ljava/lang/Object;

    .line 17
    move-result-object v3

    .line 18
    check-cast v3, Landroidx/compose/ui/semantics/b0;

    .line 20
    if-eqz v3, :cond_1

    .line 22
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/b0;->b()Landroidx/compose/ui/semantics/z;

    .line 25
    move-result-object v3

    .line 26
    if-nez v3, :cond_0

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    invoke-static {}, Landroidx/compose/ui/contentcapture/j;->a()V

    .line 32
    invoke-virtual {p1}, Landroidx/compose/ui/contentcapture/b;->s()Landroidx/compose/ui/platform/AndroidComposeView;

    .line 35
    move-result-object v4

    .line 36
    invoke-virtual {v4}, Landroid/view/View;->getAutofillId()Landroid/view/autofill/AutofillId;

    .line 39
    move-result-object v4

    .line 40
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/z;->s()I

    .line 43
    move-result v5

    .line 44
    int-to-long v5, v5

    .line 45
    invoke-static {v4, v5, v6}, Landroidx/compose/ui/contentcapture/i;->a(Landroid/view/autofill/AutofillId;J)Landroid/view/translation/ViewTranslationRequest$Builder;

    .line 48
    move-result-object v4

    .line 49
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 52
    move-result-object v3

    .line 53
    sget-object v5, Landroidx/compose/ui/semantics/f0;->a:Landroidx/compose/ui/semantics/f0;

    .line 55
    invoke-virtual {v5}, Landroidx/compose/ui/semantics/f0;->N()Landroidx/compose/ui/semantics/j0;

    .line 58
    move-result-object v5

    .line 59
    invoke-static {v3, v5}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 62
    move-result-object v3

    .line 63
    move-object v5, v3

    .line 64
    check-cast v5, Ljava/util/List;

    .line 66
    if-eqz v5, :cond_1

    .line 68
    const/16 v12, 0x3e

    .line 70
    const/4 v13, 0x0

    .line 71
    const-string v6, "\n"

    .line 73
    const/4 v7, 0x0

    .line 74
    const/4 v8, 0x0

    .line 75
    const/4 v9, 0x0

    .line 76
    const/4 v10, 0x0

    .line 77
    const/4 v11, 0x0

    .line 78
    invoke-static/range {v5 .. v13}, Landroidx/compose/ui/util/e;->r(Ljava/util/List;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    .line 81
    move-result-object v3

    .line 82
    if-eqz v3, :cond_1

    .line 84
    new-instance v5, Landroidx/compose/ui/text/f;

    .line 86
    const/4 v6, 0x0

    .line 87
    const/4 v7, 0x2

    .line 88
    invoke-direct {v5, v3, v6, v7, v6}, Landroidx/compose/ui/text/f;-><init>(Ljava/lang/String;Ljava/util/List;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 91
    const-string v3, "android:text"

    .line 93
    invoke-static {v5}, Landroidx/compose/ui/contentcapture/f;->a(Ljava/lang/CharSequence;)Landroid/view/translation/TranslationRequestValue;

    .line 96
    move-result-object v5

    .line 97
    invoke-static {v4, v3, v5}, Landroidx/compose/ui/contentcapture/g;->a(Landroid/view/translation/ViewTranslationRequest$Builder;Ljava/lang/String;Landroid/view/translation/TranslationRequestValue;)Landroid/view/translation/ViewTranslationRequest$Builder;

    .line 100
    invoke-static {v4}, Landroidx/compose/ui/contentcapture/h;->a(Landroid/view/translation/ViewTranslationRequest$Builder;)Landroid/view/translation/ViewTranslationRequest;

    .line 103
    move-result-object v3

    .line 104
    move-object/from16 v4, p4

    .line 106
    invoke-interface {v4, v3}, Ljava/util/function/Consumer;->accept(Ljava/lang/Object;)V

    .line 109
    goto :goto_2

    .line 110
    :cond_1
    :goto_1
    move-object/from16 v4, p4

    .line 112
    :goto_2
    add-int/lit8 v2, v2, 0x1

    .line 114
    goto :goto_0

    .line 115
    :cond_2
    return-void
.end method

.method public final d(Landroidx/compose/ui/contentcapture/b;Landroid/util/LongSparseArray;)V
    .locals 2
    .param p1    # Landroidx/compose/ui/contentcapture/b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroid/util/LongSparseArray;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/x0;
        value = 0x1f
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/contentcapture/b;",
            "Landroid/util/LongSparseArray<",
            "Landroid/view/translation/ViewTranslationResponse;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x1f

    .line 5
    if-ge v0, v1, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 15
    move-result-object v0

    .line 16
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 19
    move-result-object v1

    .line 20
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_1

    .line 26
    invoke-direct {p0, p1, p2}, Landroidx/compose/ui/contentcapture/b$c;->b(Landroidx/compose/ui/contentcapture/b;Landroid/util/LongSparseArray;)V

    .line 29
    return-void

    .line 30
    :cond_1
    invoke-virtual {p1}, Landroidx/compose/ui/contentcapture/b;->s()Landroidx/compose/ui/platform/AndroidComposeView;

    .line 33
    move-result-object v0

    .line 34
    new-instance v1, Landroidx/compose/ui/contentcapture/k;

    .line 36
    invoke-direct {v1, p1, p2}, Landroidx/compose/ui/contentcapture/k;-><init>(Landroidx/compose/ui/contentcapture/b;Landroid/util/LongSparseArray;)V

    .line 39
    invoke-virtual {v0, v1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 42
    return-void
.end method
